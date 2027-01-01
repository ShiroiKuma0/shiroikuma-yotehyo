package org.fossify.calendar.helpers

import android.content.Context
import org.fossify.calendar.R
import org.fossify.calendar.extensions.ThemeSlot
import org.fossify.calendar.extensions.config
import org.fossify.calendar.extensions.themeColor
import org.fossify.calendar.models.CalendarEntity
import org.fossify.calendar.models.Event
import org.fossify.calendar.views.FilterHead
import org.fossify.calendar.views.FilterModel
import org.fossify.calendar.views.FilterPrefs
import org.fossify.commons.R as CR

/**
 * What narrows the results of the search: one calendar, and appointments or to-dos. Kept only while the search is open.
 * The calendars switched off in the views are not searched at all, so they are not offered here.
 */
class SearchFilters {
    private var calendarId: Long? = null
    private var kind: String? = null

    val isOn: Boolean get() = calendarId != null || kind != null

    fun clear() {
        calendarId = null
        kind = null
    }

    fun chooseCalendar(id: String?) {
        calendarId = id?.toLongOrNull()
    }

    /** Appointments and to-dos are each other's opposite: a tap on the one that is on changes to the other. */
    fun tapKind(id: String) {
        kind = when {
            kind != id -> id
            id == KIND_EVENT -> KIND_TASK
            else -> KIND_EVENT
        }
    }

    fun clearKind() {
        kind = null
    }

    fun matches(event: Event): Boolean =
        (calendarId == null || event.calendarId == calendarId) && (kind == null || event.isTask() == (kind == KIND_TASK))

    /** [found]: everything the search found so far; [hasMore]: the time searched does not reach over all appointments. */
    fun model(context: Context, calendars: List<CalendarEntity>, found: List<Event>, hasMore: Boolean): FilterModel {
        val perCalendar = found.groupingBy { it.calendarId }.eachCount()
        val shown = context.config.displayCalendars
        val tasks = found.count { it.isTask() }
        return FilterModel().apply {
            stateLabel = context.getString(R.string.filter_head_calendars)
            stateIcon = R.drawable.ic_calendar_vector
            allColor = context.themeColor(ThemeSlot.FILTER_BASE)
            calendars.filter { it.id.toString() in shown }.sortedBy { it.title.lowercase() }.mapTo(states) {
                FilterModel.State(it.id.toString(), it.title, 0, it.color, perCalendar[it.id] ?: 0)
            }
            if (states.isNotEmpty() && state(calendarId?.toString()) == null) {
                calendarId = null
            }
            chosenState = calendarId?.toString()
            defaultPins = states.filter { it.count > 0 }.map { FilterPrefs.pin(FilterHead.GROUP_STATE, it.id) }
            groups += kindGroup(context, found.size - tasks, tasks)
            this.found = if (isOn) found.count(::matches) else found.size
            total = if (isOn) found.size else -1
            this.hasMore = hasMore
        }
    }

    private fun kindGroup(context: Context, events: Int, tasks: Int): FilterModel.Group {
        val eventColor = context.themeColor(ThemeSlot.FILTER_KIND_EVENT)
        val taskColor = context.themeColor(ThemeSlot.FILTER_KIND_TASK)
        val label = context.getString(R.string.filter_head_kind)
        return FilterModel.Group(GROUP_KIND, label, CR.drawable.ic_filter_vector, eventColor).apply {
            chips += FilterModel.Chip(KIND_EVENT, context.getString(R.string.event), R.drawable.ic_calendar_vector, eventColor).apply {
                count = events
                on = kind == KIND_EVENT
                help = context.getString(R.string.filter_head_kind_event_help)
            }
            chips += FilterModel.Chip(KIND_TASK, context.getString(R.string.task), R.drawable.ic_task_vector, taskColor).apply {
                count = tasks
                on = kind == KIND_TASK
                help = context.getString(R.string.filter_head_kind_task_help)
            }
        }
    }

    // Stored with the order and the pins: never rename one.
    private companion object {
        const val GROUP_KIND = "kind"
        const val KIND_EVENT = "event"
        const val KIND_TASK = "task"
    }
}
