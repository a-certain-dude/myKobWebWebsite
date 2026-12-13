package org.quanbis.mywebsite.site.components.layouts

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.layout.Layout
import org.jetbrains.compose.web.css.cssRem
import org.quanbis.mywebsite.site.components.sections.Header

@Layout
@Composable
fun PageLayout(content: @Composable () -> Unit) {
    // TODO: Add any other parts that all your pages share, like a footer
    Column(Modifier.fillMaxSize()) {
        Header()
        Column(
            Modifier.fillMaxWidth().padding(2.cssRem),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            content()
        }
    }
}
