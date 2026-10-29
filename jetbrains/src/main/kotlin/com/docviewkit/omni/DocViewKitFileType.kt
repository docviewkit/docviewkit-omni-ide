package com.docviewkit.omni

import com.intellij.icons.AllIcons
import com.intellij.openapi.fileTypes.FileType
import javax.swing.Icon

class DocViewKitFileType private constructor() : FileType {
    override fun getName(): String = "DocViewKit Omni"
    override fun getDescription(): String = "DocViewKit Omni document"
    override fun getDefaultExtension(): String = "docx"
    override fun getIcon(): Icon = AllIcons.FileTypes.Any_type
    override fun isBinary(): Boolean = true

    companion object {
        @JvmField
        val INSTANCE = DocViewKitFileType()
    }
}
