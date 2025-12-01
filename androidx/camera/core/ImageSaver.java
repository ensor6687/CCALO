package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.internal.compat.workaround.ExifRotationAvailability;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class ImageSaver implements Runnable {
    private static final int COPY_BUFFER_SIZE = 1024;
    private static final int NOT_PENDING = 0;
    private static final int PENDING = 1;
    private static final String TAG = "ImageSaver";
    private static final String TEMP_FILE_PREFIX = "CameraX";
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    private final OnImageSavedCallback mCallback;
    private final ImageProxy mImage;
    private final int mJpegQuality;
    private final int mOrientation;
    private final ImageCapture.OutputFileOptions mOutputFileOptions;
    private final Executor mSequentialIoExecutor;
    private final Executor mUserCallbackExecutor;

    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
    public interface OnImageSavedCallback {
        void onError(SaveError saveError, String str, Throwable th);

        void onImageSaved(ImageCapture.OutputFileResults outputFileResults);
    }

    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    ImageSaver(ImageProxy imageProxy, ImageCapture.OutputFileOptions outputFileOptions, int i, int i2, Executor executor, Executor executor2, OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i;
        this.mJpegQuality = i2;
        this.mCallback = onImageSavedCallback;
        this.mUserCallbackExecutor = executor;
        this.mSequentialIoExecutor = executor2;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        final File fileSaveImageToTempFile = saveImageToTempFile();
        if (fileSaveImageToTempFile != null) {
            this.mSequentialIoExecutor.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m129lambda$run$0$androidxcameracoreImageSaver(fileSaveImageToTempFile);
                }
            });
        }
    }

    private File saveImageToTempFile() throws IOException {
        File fileCreateTempFile;
        SaveError saveError;
        String str;
        Throwable th;
        ImageProxy imageProxy;
        try {
            if (isSaveToFile()) {
                fileCreateTempFile = new File(this.mOutputFileOptions.getFile().getParent(), TEMP_FILE_PREFIX + UUID.randomUUID().toString() + TEMP_FILE_SUFFIX);
            } else {
                fileCreateTempFile = File.createTempFile(TEMP_FILE_PREFIX, TEMP_FILE_SUFFIX);
            }
            try {
                imageProxy = this.mImage;
            } catch (ImageUtil.CodecFailedException e) {
                int i = AnonymousClass1.$SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[e.getFailureType().ordinal()];
                if (i == 1) {
                    saveError = SaveError.ENCODE_FAILED;
                    str = "Failed to encode mImage";
                    th = e;
                } else if (i == 2) {
                    saveError = SaveError.CROP_FAILED;
                    str = "Failed to crop mImage";
                    th = e;
                } else {
                    saveError = SaveError.UNKNOWN;
                    str = "Failed to transcode mImage";
                    th = e;
                }
            } catch (IOException e2) {
                e = e2;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            } catch (IllegalArgumentException e3) {
                e = e3;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(imageToJpegByteArray(this.mImage, this.mJpegQuality));
                    Exif exifCreateFromFile = Exif.createFromFile(fileCreateTempFile);
                    Exif.createFromImageProxy(this.mImage).copyToCroppedImage(exifCreateFromFile);
                    if (!new ExifRotationAvailability().shouldUseExifOrientation(this.mImage)) {
                        exifCreateFromFile.rotate(this.mOrientation);
                    }
                    ImageCapture.Metadata metadata = this.mOutputFileOptions.getMetadata();
                    if (metadata.isReversedHorizontal()) {
                        exifCreateFromFile.flipHorizontally();
                    }
                    if (metadata.isReversedVertical()) {
                        exifCreateFromFile.flipVertically();
                    }
                    if (metadata.getLocation() != null) {
                        exifCreateFromFile.attachLocation(this.mOutputFileOptions.getMetadata().getLocation());
                    }
                    exifCreateFromFile.save();
                    fileOutputStream.close();
                    if (imageProxy != null) {
                        imageProxy.close();
                    }
                    th = null;
                    saveError = null;
                    str = null;
                    if (saveError == null) {
                        return fileCreateTempFile;
                    }
                    postError(saveError, str, th);
                    fileCreateTempFile.delete();
                    return null;
                } finally {
                }
            } catch (Throwable th2) {
                if (imageProxy != null) {
                    try {
                        imageProxy.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e4) {
            postError(SaveError.FILE_IO_FAILED, "Failed to create temp file", e4);
            return null;
        }
    }

    /* renamed from: androidx.camera.core.ImageSaver$1, reason: invalid class name */
    /* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType;

        static {
            int[] iArr = new int[ImageUtil.CodecFailedException.FailureType.values().length];
            $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType = iArr;
            try {
                iArr[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private byte[] imageToJpegByteArray(ImageProxy imageProxy, int i) throws ImageUtil.CodecFailedException {
        boolean zShouldCropImage = ImageUtil.shouldCropImage(imageProxy);
        int format = imageProxy.getFormat();
        if (format == 256) {
            if (!zShouldCropImage) {
                return ImageUtil.jpegImageToJpegByteArray(imageProxy);
            }
            return ImageUtil.jpegImageToJpegByteArray(imageProxy, imageProxy.getCropRect(), i);
        }
        if (format == 35) {
            return ImageUtil.yuvImageToJpegByteArray(imageProxy, zShouldCropImage ? imageProxy.getCropRect() : null, i);
        }
        Logger.w(TAG, "Unrecognized image format: " + format);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* renamed from: copyTempFileToDestination, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m129lambda$run$0$androidxcameracoreImageSaver(java.io.File r5) {
        /*
            r4 = this;
            androidx.core.util.Preconditions.checkNotNull(r5)
            r3 = 0
            boolean r0 = r4.isSaveToMediaStore()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 == 0) goto L54
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            android.content.ContentValues r0 = r0.getContentValues()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 == 0) goto L32
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            android.content.ContentValues r0 = r0.getContentValues()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            r2.<init>(r0)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
        L1d:
            r0 = 1
            r4.setContentValuePending(r2, r0)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            android.net.Uri r0 = r0.getSaveCollection()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            android.net.Uri r1 = r1.insert(r0, r2)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            goto L38
        L32:
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            r2.<init>()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            goto L1d
        L38:
            if (r1 != 0) goto L3f
            androidx.camera.core.ImageSaver$SaveError r2 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED     // Catch: java.lang.IllegalArgumentException -> L50 java.io.IOException -> L52 java.lang.Throwable -> La5
            java.lang.String r0 = "Failed to insert URI."
            goto L98
        L3f:
            boolean r0 = r4.copyTempFileToUri(r5, r1)     // Catch: java.lang.IllegalArgumentException -> L50 java.io.IOException -> L52 java.lang.Throwable -> La5
            if (r0 != 0) goto L4d
            androidx.camera.core.ImageSaver$SaveError r2 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED     // Catch: java.lang.IllegalArgumentException -> L50 java.io.IOException -> L52 java.lang.Throwable -> La5
            java.lang.String r0 = "Failed to save to URI."
        L49:
            r4.setUriNotPending(r1)     // Catch: java.lang.IllegalArgumentException -> L50 java.io.IOException -> L52 java.lang.Throwable -> La5
            goto L98
        L4d:
            r2 = r3
            r0 = r2
            goto L49
        L50:
            r3 = move-exception
            goto L90
        L52:
            r3 = move-exception
            goto L90
        L54:
            boolean r0 = r4.isSaveToOutputStream()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 == 0) goto L64
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            java.io.OutputStream r0 = r0.getOutputStream()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            r4.copyTempFileToOutputStream(r5, r0)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            goto L95
        L64:
            boolean r0 = r4.isSaveToFile()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 == 0) goto L95
            androidx.camera.core.ImageCapture$OutputFileOptions r0 = r4.mOutputFileOptions     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            java.io.File r1 = r0.getFile()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            boolean r0 = r1.exists()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 == 0) goto L79
            r1.delete()     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
        L79:
            boolean r0 = r5.renameTo(r1)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            if (r0 != 0) goto L88
            androidx.camera.core.ImageSaver$SaveError r2 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            java.lang.String r0 = "Failed to rename file."
        L83:
            android.net.Uri r1 = android.net.Uri.fromFile(r1)     // Catch: java.io.IOException -> L8b java.lang.IllegalArgumentException -> L8d java.lang.Throwable -> La5
            goto L98
        L88:
            r2 = r3
            r0 = r2
            goto L83
        L8b:
            r0 = move-exception
            goto L8e
        L8d:
            r0 = move-exception
        L8e:
            r1 = r3
            r3 = r0
        L90:
            androidx.camera.core.ImageSaver$SaveError r2 = androidx.camera.core.ImageSaver.SaveError.FILE_IO_FAILED     // Catch: java.lang.Throwable -> La5
            java.lang.String r0 = "Failed to write destination file."
            goto L98
        L95:
            r1 = r3
            r2 = r1
            r0 = r2
        L98:
            r5.delete()
            if (r2 == 0) goto La1
            r4.postError(r2, r0, r3)
        La0:
            return
        La1:
            r4.postSuccess(r1)
            goto La0
        La5:
            r0 = move-exception
            r5.delete()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageSaver.m129lambda$run$0$androidxcameracoreImageSaver(java.io.File):void");
    }

    private boolean isSaveToMediaStore() {
        return (this.mOutputFileOptions.getSaveCollection() == null || this.mOutputFileOptions.getContentResolver() == null || this.mOutputFileOptions.getContentValues() == null) ? false : true;
    }

    private boolean isSaveToFile() {
        return this.mOutputFileOptions.getFile() != null;
    }

    private boolean isSaveToOutputStream() {
        return this.mOutputFileOptions.getOutputStream() != null;
    }

    private void setUriNotPending(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            setContentValuePending(contentValues, 0);
            this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
        }
    }

    private void setContentValuePending(ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    private boolean copyTempFileToUri(File file, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream == null) {
                return false;
            }
            outputStreamOpenOutputStream.close();
            return false;
        }
        try {
            copyTempFileToOutputStream(file, outputStreamOpenOutputStream);
            if (outputStreamOpenOutputStream == null) {
                return true;
            }
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void copyTempFileToOutputStream(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    outputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void postSuccess(final Uri uri) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m128lambda$postSuccess$1$androidxcameracoreImageSaver(uri);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    /* renamed from: lambda$postSuccess$1$androidx-camera-core-ImageSaver, reason: not valid java name */
    /* synthetic */ void m128lambda$postSuccess$1$androidxcameracoreImageSaver(Uri uri) {
        this.mCallback.onImageSaved(new ImageCapture.OutputFileResults(uri));
    }

    private void postError(final SaveError saveError, final String str, final Throwable th) {
        try {
            this.mUserCallbackExecutor.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m127lambda$postError$2$androidxcameracoreImageSaver(saveError, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    /* renamed from: lambda$postError$2$androidx-camera-core-ImageSaver, reason: not valid java name */
    /* synthetic */ void m127lambda$postError$2$androidxcameracoreImageSaver(SaveError saveError, String str, Throwable th) {
        this.mCallback.onError(saveError, str, th);
    }
}
