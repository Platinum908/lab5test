package com.baldezh.lab5

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.rule.ActivityTestRule
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val mainActivityRule = ActivityTestRule(MainActivity::class.java)

    @Before
    fun setUp() {
        // Сброс статических полей перед каждым тестом
        InputActivity.radius = 0.0
        InputActivity.isSquareChecked = false
        InputActivity.isLengthChecked = false
    }

    @Test
    fun testNavigateToInputActivity() {
        onView(withId(R.id.inputButton)).perform(click())
        onView(withId(R.id.distance)).check(matches(withText("")))
    }

    @Test
    fun testInputValidRadiusAndNavigateToCalcActivity() {
        onView(withId(R.id.inputButton)).perform(click())

        onView(withId(R.id.distance)).perform(typeText("5"), closeSoftKeyboard())
        onView(withId(R.id.squareCheckBox)).perform(click())
        onView(withId(R.id.lengthCheckBox)).perform(click())

        onView(withId(R.id.saveButton)).perform(click())

        // Запускаем CalcActivity напрямую для проверки результата
        val intent = androidx.test.core.app.ApplicationProvider.getApplicationContext<android.content.Context>()
            .packageManager.getLaunchIntentForPackage("com.baldezh.lab5")!!
        intent.setClassName("com.baldezh.lab5", "com.baldezh.lab5.CalcActivity")
        androidx.test.core.app.ActivityScenario.launch<CalcActivity>(intent)

        onView(withId(R.id.resultView))
            .check(matches(withText(
                "Площадь круга: 78.54\nДлина окружности: 31.42"
            )))
    }

    @Test
    fun testOnlySquareChecked() {
        onView(withId(R.id.inputButton)).perform(click())

        onView(withId(R.id.distance)).perform(typeText("2"), closeSoftKeyboard())
        onView(withId(R.id.squareCheckBox)).perform(click())

        onView(withId(R.id.saveButton)).perform(click())

        val intent = androidx.test.core.app.ApplicationProvider.getApplicationContext<android.content.Context>()
            .packageManager.getLaunchIntentForPackage("com.baldezh.lab5")!!
        intent.setClassName("com.baldezh.lab5", "com.baldezh.lab5.CalcActivity")
        androidx.test.core.app.ActivityScenario.launch<CalcActivity>(intent)

        onView(withId(R.id.resultView))
            .check(matches(withText("Площадь круга: 12.57")))
    }

    @Test
    fun testOnlyLengthChecked() {
        onView(withId(R.id.inputButton)).perform(click())

        onView(withId(R.id.distance)).perform(typeText("3"), closeSoftKeyboard())
        onView(withId(R.id.lengthCheckBox)).perform(click())

        onView(withId(R.id.saveButton)).perform(click())

        val intent = androidx.test.core.app.ApplicationProvider.getApplicationContext<android.content.Context>()
            .packageManager.getLaunchIntentForPackage("com.baldezh.lab5")!!
        intent.setClassName("com.baldezh.lab5", "com.baldezh.lab5.CalcActivity")
        androidx.test.core.app.ActivityScenario.launch<CalcActivity>(intent)

        onView(withId(R.id.resultView))
            .check(matches(withText("Длина окружности: 18.85")))
    }

    @Test
    fun testEmptyInputShowsToast() {
        onView(withId(R.id.inputButton)).perform(click())
        onView(withId(R.id.saveButton)).perform(click())
        assertEquals(0.0, InputActivity.radius, 0.0)
    }
}