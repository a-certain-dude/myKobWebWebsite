package org.quanbis.mywebsite.site.pages

import androidx.compose.runtime.*
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.components.navigation.Link
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Page
@Layout(".components.layouts.PageLayout")
@Composable
fun HomePage() {
    // TODO: Replace the following with your own content
    P { Text("THIS PAGE INTENTIONALLY LEFT BLANK") }

    Link("/about", "About")
}
