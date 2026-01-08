package ru.kkuzmichev.simpleappforespresso;


import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static ru.kkuzmichev.simpleappforespresso.CustomViewAssertions.isRecycleView;
import static ru.kkuzmichev.simpleappforespresso.CustomViewMatcher.recyclerViewSizeMatcher;

import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.ViewInteraction;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
public class IdlingResourcesTest {
    private ViewInteraction appCompatImageButton = onView(withContentDescription("Open navigation drawer"));
    private ViewInteraction navigationMenuItemView = onView(withId(R.id.nav_gallery));
    private ViewInteraction itemSeven = onView(allOf(withId(R.id.item_number), withText("7")));
    private ViewInteraction recycleListing = onView(withId(R.id.recycle_view));

    @Before
    public void registerIdlingResources() {
        IdlingRegistry.getInstance().register(EspressoIdlingResources.idlingResource);
    }

    @After
    public void unregisterIdlingResources() {
        IdlingRegistry.getInstance().unregister(EspressoIdlingResources.idlingResource);
    }

    @Rule
    public ActivityScenarioRule<MainActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void idlingResourcesTest() {
        appCompatImageButton.check(matches(isDisplayed()));
        appCompatImageButton.perform(click());
        navigationMenuItemView.check(matches(isDisplayed()));
        navigationMenuItemView.perform(click());
        itemSeven.check(matches(withText("7")));
    }

    @Test
    public void checkNumberElementsTest() {
        appCompatImageButton.check(matches(isDisplayed()));
        appCompatImageButton.perform(click());
        navigationMenuItemView.check(matches(isDisplayed()));
        navigationMenuItemView.perform(click());
        recycleListing.check(matches(isDisplayed()));
        recycleListing.check(matches(recyclerViewSizeMatcher(10)));
    }

    @Test
    public void checkThatListIsListTest() {
        appCompatImageButton.check(matches(isDisplayed()));
        appCompatImageButton.perform(click());
        navigationMenuItemView.check(matches(isDisplayed()));
        navigationMenuItemView.perform(click());
        recycleListing.check(isRecycleView());
    }

}
