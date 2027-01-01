package org.fossify.calendar.activities

import org.fossify.calendar.extensions.withAppLanguage
import android.content.Context
import android.content.Intent
import org.fossify.calendar.extensions.getNewEventTimestampFromCode
import org.fossify.calendar.helpers.*
import org.fossify.commons.activities.BaseSplashActivity
import org.joda.time.DateTime

// Commons' sideloading detection is neutralised app-wide in App.onCreate, plus a resource keep
// rule (res/raw/keep.xml) keeps the drawable it probes, so there is nothing to handle here.
class SplashActivity : BaseSplashActivity() {
    override fun attachBaseContext(newBase: Context) = super.attachBaseContext(newBase.withAppLanguage())

    override fun initActivity() {
        when {
            intent.extras?.containsKey(DAY_CODE) == true -> Intent(this, MainActivity::class.java).apply {
                // not a start by hand: MainActivity asks for the access to all files only then
                action = Intent.ACTION_VIEW
                putExtra(DAY_CODE, intent.getStringExtra(DAY_CODE))
                putExtra(VIEW_TO_OPEN, intent.getIntExtra(VIEW_TO_OPEN, LAST_VIEW))
                startActivity(this)
            }

            intent.extras?.containsKey(EVENT_ID) == true -> Intent(this, MainActivity::class.java).apply {
                action = Intent.ACTION_VIEW
                putExtra(EVENT_ID, intent.getLongExtra(EVENT_ID, 0L))
                putExtra(EVENT_OCCURRENCE_TS, intent.getLongExtra(EVENT_OCCURRENCE_TS, 0L))
                putExtra(IS_TASK, intent.getBooleanExtra(IS_TASK, false))
                startActivity(this)
            }

            intent.action == SHORTCUT_NEW_EVENT -> {
                val dayCode = Formatter.getDayCodeFromDateTime(DateTime())
                Intent(this, EventActivity::class.java).apply {
                    putExtra(NEW_EVENT_START_TS, getNewEventTimestampFromCode(dayCode))
                    startActivity(this)
                }
            }

            intent.action == SHORTCUT_NEW_TASK -> {
                val dayCode = Formatter.getDayCodeFromDateTime(DateTime())
                Intent(this, TaskActivity::class.java).apply {
                    putExtra(NEW_EVENT_START_TS, getNewEventTimestampFromCode(dayCode))
                    startActivity(this)
                }
            }

            else -> startActivity(Intent(this, MainActivity::class.java))
        }
        finish()
    }
}
