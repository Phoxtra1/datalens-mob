package com.amineva.datalens.mobile.config

/**
 * Public client configuration only.
 *
 * The publishable/anon key is safe to ship in a client when Supabase RLS is
 * correctly configured. Never place a service-role key in this application.
 */
data class BackendConfig(
    val supabaseUrl: String,
    val publishableKey: String
) {
    val isConfigured: Boolean
        get() = supabaseUrl.startsWith("https://") &&
            publishableKey.isNotBlank() &&
            !publishableKey.startsWith("YOUR_")

    companion object {
        const val PROJECT_ID = "feszkcqrozbktfztaalq"
        const val SUPABASE_URL = "https://feszkcqrozbktfztaalq.supabase.co"
    }
}
