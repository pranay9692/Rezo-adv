package com.radioactive11.rezo.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.radioactive11.rezo.R
import com.radioactive11.rezo.data.AppPrefs
import com.radioactive11.rezo.ui.theme.Spacing

/**
 * Your photo (or your initial on orange) at the end of a tab's top bar. Tapping it shows who's
 * signed in and "Log out", like the iPhone app's AccountButton and rezo-web's AccountMenu.
 *
 * Plain values in, so it doesn't depend on the sign-in code: [name] is the person's full name if
 * they have one, [email] their email, [photoUrl] their profile photo.
 */
@Composable
fun AccountButton(
    name: String?,
    email: String?,
    photoUrl: String?,
    onLogOut: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val accountLabel = stringResource(R.string.components_account)
    IconButton(
        onClick = { AppPrefs.showSettings = true },
        modifier = modifier.semantics { contentDescription = accountLabel },
    ) {
        Icon(painterResource(R.drawable.ic_more_vert), contentDescription = null)
    }
}

@Preview
@Composable
private fun AccountButtonPreview() {
    PreviewSurface {
        Row(Modifier.padding(horizontal = Spacing.s4)) {
            AccountButton(name = "Sam Rivera", email = "sam@example.com", photoUrl = null, onLogOut = {})
            AccountButton(name = null, email = "nova@example.com", photoUrl = "https://example.com/me.jpg", onLogOut = {})
        }
    }
}
