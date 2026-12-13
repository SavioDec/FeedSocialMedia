package com.smdecaro.feedsocialmedia

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class. The @HiltAndroidApp annotation makes Hilt generate the application-level
 * dependency container that every other injected class hangs from.
 */
@HiltAndroidApp
class FeedSocialMediaApp : Application()
