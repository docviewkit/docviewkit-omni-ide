package com.docviewkit.omni

import com.intellij.openapi.fileTypes.FileTypeManager
import com.intellij.openapi.fileTypes.INativeFileType
import com.intellij.openapi.project.DumbAware
import com.intellij.testFramework.fixtures.BasePlatformTestCase

class FileTypeRegistrationTest : BasePlatformTestCase() {
    fun testSupportedDocumentsReachTheInternalEditor() {
        val extensions = requireNotNull(javaClass.getResourceAsStream("/viewer/extensions.txt"))
            .bufferedReader().use { it.readLines().filter(String::isNotBlank) }
        for (extension in extensions) {
            val type = FileTypeManager.getInstance().getFileTypeByFileName("document.$extension")
            assertEquals(extension, "DocViewKit Omni", type.name)
            assertFalse("$extension must not launch an external application", type is INativeFileType)
        }
        val word = myFixture.tempDirFixture.createFile("行政复议申请书.docx")
        assertEquals("DocViewKit Omni", word.fileType.name)
        assertTrue(DocViewKitFileEditorProvider().accept(project, word))
        assertTrue(DumbAware::class.java.isAssignableFrom(DocViewKitFileEditorProvider::class.java))
        assertEquals("DocViewKit Omni", FileTypeManager.getInstance().getFileTypeByFileName("document.DOCX").name)
        assertFalse(DocViewKitFileEditorProvider().accept(project, myFixture.tempDirFixture.createFile("source.kt")))
    }
}
