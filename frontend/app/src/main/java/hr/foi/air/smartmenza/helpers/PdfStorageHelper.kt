package hr.foi.air.smartmenza.helpers

import android.content.Context
import android.os.Environment
import android.util.Log
import java.io.File
import java.io.FileOutputStream

object PdfStorageHelper {

    private const val TAG = "PdfStorage"

    fun savePdfToDocuments(
        context: Context,
        fileName: String,
        pdfBytes: ByteArray
    ): File? {
        return try {
            val documentsDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS)
                ?: throw IllegalStateException("Documents directory not available")

            if (!documentsDir.exists()) {
                documentsDir.mkdirs()
            }

            val file = File(documentsDir, fileName)

            FileOutputStream(file).use { fos ->
                fos.write(pdfBytes)
                fos.flush()
            }

            Log.d(TAG, "PDF saved to Documents: ${file.absolutePath}")
            file

        } catch (e: Exception) {
            Log.e(TAG, "Failed to save PDF to Documents", e)
            null
        }
    }
}
