package app.chompass.data

import android.content.Context
import app.chompass.AppContainer
import app.chompass.ChompassApp

/** Robolectric has no AndroidKeyStore. Keep credentials in test-only preferences. */
internal fun testAppContainer(app: ChompassApp): AppContainer =
    AppContainer(app) { context ->
        KeyStore(context, context.getSharedPreferences("test-keys", Context.MODE_PRIVATE))
    }
