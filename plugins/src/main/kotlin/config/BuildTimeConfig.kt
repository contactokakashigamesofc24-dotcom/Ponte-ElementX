/*
 * Based on Element X Android, licensed under GNU AGPL v3.
 * See the repository LICENSE and the upstream copyright notices.
 */

package config

object BuildTimeConfig {
    const val APPLICATION_ID = "com.luizfernando.ponte"
    const val APPLICATION_NAME = "Ponte"
    val METADATA_HOST_REVERSED: String? = "com.github.contactokakashigamesofc24-dotcom.ponte"
    val OAUTH_CLIENT_URL_PATH: String? = "apps/android"
    val URL_WEBSITE: String? = "https://github.com/contactokakashigamesofc24-dotcom/Ponte-ElementX"
    val URL_LOGO: String? = "https://github.com/contactokakashigamesofc24-dotcom/Ponte-ElementX/blob/ponte-migration/appicon/element/src/main/ic_launcher-playstore.png?raw=true"
    val URL_COPYRIGHT: String? = null
    val URL_ACCEPTABLE_USE: String? = "https://github.com/contactokakashigamesofc24-dotcom/Ponte-ElementX"
    val URL_PRIVACY: String? = "https://github.com/contactokakashigamesofc24-dotcom/Ponte-ElementX"
    val URL_POLICY: String? = "https://github.com/contactokakashigamesofc24-dotcom/Ponte-ElementX"
    val SERVICES_MAPTILER_BASE_URL: String? = null
    val SERVICES_MAPTILER_APIKEY: String? = null
    val SERVICES_MAPTILER_LIGHT_MAPID: String? = null
    val SERVICES_MAPTILER_DARK_MAPID: String? = null
    val SERVICES_POSTHOG_HOST: String? = null
    val SERVICES_POSTHOG_APIKEY: String? = null
    val SERVICES_SENTRY_DSN: String? = null
    val SERVICES_SENTRY_DSN_RUST: String? = null
    val BUG_REPORT_URL: String? = null
    val BUG_REPORT_APP_NAME: String? = "Ponte"
    const val PUSH_CONFIG_INCLUDE_FIREBASE: Boolean = true
    const val PUSH_CONFIG_INCLUDE_UNIFIED_PUSH: Boolean = true
    val PUSHER_APP_ID_RELEASE: String? = null
    val PUSHER_APP_ID_DEBUG: String? = null
    val PUSHER_APP_ID_NIGHTLY: String? = null
    const val ELEMENT_LINKS_ENABLED: Boolean = false
    const val ELEMENT_MOBILE_LINK_PATH: String = "/ponte/"
}
