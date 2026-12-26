package info.gianlucacosta.omnieditor

import java.nio.file.{Files, Path}
import javafx.stage.Stage
import info.gianlucacosta.helios.fx.workspace.Workspace
import scalafx.stage.FileChooser

private class OmniWorkspace(stage: Stage, documentFileChooser: FileChooser, codeEditor: StyledCodeEditor) extends Workspace(stage, documentFileChooser) {
  override def doNew(): Boolean = {
    codeEditor.clear()

    codeEditor.getUndoManager.forgetHistory()
    codeEditor.requestFocus()

    true
  }


  override def doOpen(sourceFile: Path): Boolean = {
    val fileContent = new String(
      Files.readAllBytes(sourceFile),
      "utf-8"
    )

    codeEditor.setText(fileContent)

    codeEditor.getUndoManager.forgetHistory()
    codeEditor.requestFocus()

    true
  }


  override def doSave(targetFile: Path): Boolean = {
    Files.write(
      targetFile,
      codeEditor.getText.getBytes("utf-8")
    )

    true
  }
}
