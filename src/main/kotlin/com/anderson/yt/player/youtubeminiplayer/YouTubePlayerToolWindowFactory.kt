package com.anderson.yt.player.youtubeminiplayer

import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.JBSplitter
import com.intellij.ui.components.JBPanel
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.components.JBTextField
import javax.swing.JButton
import com.intellij.ui.jcef.JBCefBrowser
import com.intellij.ui.content.ContentFactory
import java.awt.BorderLayout

class YouTubePlayerToolWindowFactory : ToolWindowFactory {
    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val browser = JBCefBrowser("https://www.youtube.com")

        // Botões de navegação
        val backButton = JButton("⬅ Voltar").apply {
            addActionListener {
                if (browser.cefBrowser.canGoBack()) browser.cefBrowser.goBack()
            }
        }
        val homeButton = JButton("🏠 Home").apply {
            addActionListener { browser.loadURL("https://www.youtube.com") }
        }

        // Campo opcional para digitar um link
        val urlField = JBTextField("https://www.youtube.com", 30).apply {
            addActionListener { browser.loadURL(text) }
        }

        val controls = JBPanel<JBPanel<*>>(BorderLayout()).apply {
            add(backButton, BorderLayout.WEST)
            add(homeButton, BorderLayout.CENTER)
            add(urlField, BorderLayout.EAST)
        }

        val wrapper = JBPanel<JBPanel<*>>(BorderLayout()).apply {
            add(controls, BorderLayout.NORTH)
            add(browser.component, BorderLayout.CENTER)
        }

        val content = ContentFactory.SERVICE.getInstance()
            .createContent(wrapper, "", false)
        toolWindow.contentManager.addContent(content)
    }
}
