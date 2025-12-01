package com.citronium.zbarcdvplugin;

import android.R;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import com.citronium.zbarcdvplugin.core.DisplayUtils;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ZBarCDVPlugin extends CordovaPlugin {
    private static int ICON_WIDTH = 160;
    private static final int MAX_RETRY = 2;
    private static String MESSAGE_PAUSED = "paused";
    private static String MESSAGE_STOPPED = "stopped";
    public static int REQUEST_BASE64_CAMERA_IMG = 12;
    public static int REQUEST_BASE64_GALLERY_IMG = 11;
    public static int REQUEST_SCANCODE_GALLERY_IMG = 10;
    private static int REQ_HEIGHT = 300;
    private static int REQ_WIDTH = 300;
    public static int USE_GALLERY = 13;
    private CallbackContext mCallbackContext;
    Uri mImageUri;
    private ScannerFragment scanner;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        String str2;
        this.mCallbackContext = callbackContext;
        if (str.equals("showZbar")) {
            Context applicationContext = this.f221cordova.getActivity().getApplicationContext();
            int i = jSONArray.getInt(1);
            int i2 = jSONArray.getInt(2);
            int i3 = jSONArray.getInt(3);
            int i4 = jSONArray.getInt(4);
            boolean z = jSONArray.getBoolean(5);
            boolean z2 = jSONArray.getBoolean(6);
            if ("BARCODE".equals(jSONArray.getString(0))) {
                str2 = ScannerFragment.SCAN_MODE_BAR;
            } else if ("NEWQRCODE".equals(jSONArray.getString(0))) {
                str2 = ScannerFragment.SCAN_MODE_NEW_QR;
            } else {
                str2 = ScannerFragment.SCAN_MODE_QR;
            }
            ScannerFragment scannerFragment = this.scanner;
            if (scannerFragment == null || scannerFragment.isInBackground()) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.f221cordova.getActivity().getFragmentManager().beginTransaction();
                ScannerFragment scannerFragment2 = this.scanner;
                if (scannerFragment2 != null) {
                    fragmentTransactionBeginTransaction.remove(scannerFragment2);
                }
                ScannerFragment scannerFragment3 = new ScannerFragment(this.f221cordova.getActivity());
                this.scanner = scannerFragment3;
                scannerFragment3.setScanMode(str2);
                this.scanner.setCallbackContext(callbackContext);
                Point screenResolution = DisplayUtils.getScreenResolution(applicationContext);
                if (z) {
                    this.scanner.setX(0);
                    this.scanner.setWidth(screenResolution.x);
                } else {
                    this.scanner.setX(i);
                    this.scanner.setWidth(i3);
                }
                if (z2) {
                    this.scanner.setY(0);
                    this.scanner.setHeight(screenResolution.y);
                } else {
                    this.scanner.setY(i2);
                    this.scanner.setHeight(i4);
                }
                fragmentTransactionBeginTransaction.add(R.id.content, this.scanner, "Scanner");
                fragmentTransactionBeginTransaction.commit();
            } else {
                this.scanner.reStartScanner();
            }
            return true;
        }
        if (str.equals("pauseZbar")) {
            ScannerFragment scannerFragment4 = this.scanner;
            if (scannerFragment4 != null) {
                scannerFragment4.pauseScanner();
            }
            this.mCallbackContext.success(MESSAGE_PAUSED);
            return true;
        }
        File fileCreateImageFile = null;
        if (str.equals("stopZbar")) {
            ScannerFragment scannerFragment5 = this.scanner;
            if (scannerFragment5 != null) {
                try {
                    scannerFragment5.stopScanner();
                    this.f221cordova.getActivity().getFragmentManager().beginTransaction().remove(this.scanner).commitAllowingStateLoss();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.scanner = null;
            this.mCallbackContext.success(MESSAGE_STOPPED);
            return true;
        }
        if (str.equals("showImagePicker")) {
            if (jSONArray != null && jSONArray.length() >= 2) {
                REQ_WIDTH = jSONArray.getInt(0);
                REQ_HEIGHT = jSONArray.getInt(1);
            }
            this.f221cordova.startActivityForResult(this, new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), REQUEST_SCANCODE_GALLERY_IMG);
            return true;
        }
        if (str.equals("galleryImgToBase64")) {
            this.f221cordova.startActivityForResult(this, new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), REQUEST_BASE64_GALLERY_IMG);
            return true;
        }
        if (str.equals("cameraImgToBase64")) {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(this.f221cordova.getActivity().getPackageManager()) != null) {
                try {
                    fileCreateImageFile = createImageFile();
                } catch (IOException e2) {
                    Log.e("camera ", e2.toString());
                }
                if (fileCreateImageFile != null) {
                    Uri uriFromFile = Uri.fromFile(fileCreateImageFile);
                    this.mImageUri = uriFromFile;
                    intent.putExtra("output", uriFromFile);
                    this.f221cordova.startActivityForResult(this, intent, REQUEST_BASE64_CAMERA_IMG);
                }
            }
            return true;
        }
        if (str.equals("flashAvailable")) {
            ScannerFragment scannerFragment6 = this.scanner;
            this.mCallbackContext.success(scannerFragment6 != null ? scannerFragment6.flashAvailable() : 0);
            return true;
        }
        if (str.equals("flashOn")) {
            ScannerFragment scannerFragment7 = this.scanner;
            if (scannerFragment7 != null) {
                scannerFragment7.flashOn();
            }
            this.mCallbackContext.success();
            return true;
        }
        if (str.equals("flashOff")) {
            ScannerFragment scannerFragment8 = this.scanner;
            if (scannerFragment8 != null) {
                scannerFragment8.flashOff();
            }
            this.mCallbackContext.success();
            return true;
        }
        if (str.equals("zbarScanFromBase64")) {
            return parseAndScanBase64Image(jSONArray.getString(0), callbackContext);
        }
        return false;
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) throws IOException {
        Log.d("TAG", "--- on activity result: " + i + ", " + i2);
        Bitmap bitmapDecodeFileDescriptor = null;
        if (i == REQUEST_SCANCODE_GALLERY_IMG) {
            if (intent == null) {
                this.mCallbackContext.success("cancelled");
                return;
            }
            Uri data = intent.getData();
            String[] strArr = {"_data"};
            Cursor cursorQuery = this.f221cordova.getActivity().getContentResolver().query(data, strArr, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                cursorQuery.close();
            } else {
                data.getPath();
            }
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f221cordova.getActivity().getContentResolver().openFileDescriptor(data, JWKParameterNames.RSA_OTHER_PRIMES__PRIME_FACTOR);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                        } catch (Throwable th) {
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                } catch (Exception e) {
                    this.mCallbackContext.error("fail");
                    e.printStackTrace();
                    Log.e("CTBC", "Scan from image exception");
                    return;
                }
            } catch (IOException unused) {
            }
            String strScanQRImage = scanQRImage(bitmapDecodeFileDescriptor);
            if (strScanQRImage == null || strScanQRImage.trim().length() <= 0) {
                strScanQRImage = "fail";
            }
            if (strScanQRImage.equals("fail")) {
                this.mCallbackContext.error("fail");
                return;
            } else {
                this.mCallbackContext.success(strScanQRImage);
                return;
            }
        }
        if (i == REQUEST_BASE64_GALLERY_IMG && intent != null) {
            String[] strArr2 = {"_data"};
            Cursor cursorQuery2 = this.f221cordova.getActivity().getContentResolver().query(intent.getData(), strArr2, null, null, null);
            cursorQuery2.moveToFirst();
            String string = cursorQuery2.getString(cursorQuery2.getColumnIndex(strArr2[0]));
            cursorQuery2.close();
            this.mCallbackContext.success(Base64.encodeToString(bmpToJpegByteArray(decodeBitmapWithDim(string, REQ_WIDTH, REQ_HEIGHT), 1), 0));
            return;
        }
        if (i == REQUEST_BASE64_CAMERA_IMG) {
            this.f221cordova.getActivity();
            if (i2 == -1) {
                this.f221cordova.getActivity().getContentResolver().notifyChange(this.mImageUri, null);
                this.f221cordova.getActivity().getContentResolver();
                try {
                    int attributeInt = new ExifInterface(this.mImageUri.getPath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                    Matrix matrix = new Matrix();
                    if (attributeInt == 6) {
                        matrix.postRotate(90.0f);
                    } else if (attributeInt == 3) {
                        matrix.postRotate(180.0f);
                    } else if (attributeInt == 8) {
                        matrix.postRotate(270.0f);
                    }
                    Bitmap bitmapDecodeBitmapWithDim = decodeBitmapWithDim(this.mImageUri.getPath(), REQ_WIDTH, REQ_HEIGHT);
                    if (attributeInt == 6 || attributeInt == 3 || attributeInt == 8) {
                        bitmapDecodeBitmapWithDim = Bitmap.createBitmap(bitmapDecodeBitmapWithDim, 0, 0, bitmapDecodeBitmapWithDim.getWidth(), bitmapDecodeBitmapWithDim.getHeight(), matrix, true);
                    }
                    String strEncodeToString = Base64.encodeToString(bmpToJpegByteArray(bitmapDecodeBitmapWithDim, 1), 0);
                    Intent intent2 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent2.setData(this.mImageUri);
                    this.f221cordova.getActivity().sendBroadcast(intent2);
                    this.mCallbackContext.success(strEncodeToString);
                } catch (Exception e2) {
                    Log.e("camera", "Failed to load", e2);
                }
            }
        }
    }

    public String scanQRImage(Bitmap bitmap) {
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        try {
            return new MultiFormatReader().decode(new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(bitmap.getWidth(), bitmap.getHeight(), iArr)))).getText();
        } catch (Exception e) {
            Log.e("QrTest", "Error decoding barcode", e);
            return null;
        }
    }

    private Bitmap decodeBitmapWithDim(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = calculateInSampleSize(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 > i2 && i7 / i5 > i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    private byte[] bmpToJpegByteArray(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i > 1) {
            bitmap = Bitmap.createScaledBitmap(bitmap, width / i, height / i, true);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private File createImageFile() throws IOException {
        return File.createTempFile("easypay_jpeg", ".jpg", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    private boolean parseAndScanBase64Image(String str, CallbackContext callbackContext) {
        byte[] bArrDecode = Base64.decode(str, 2);
        String strScanQRImage = scanQRImage(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
        if (strScanQRImage != null && strScanQRImage.length() > 0) {
            callbackContext.success(strScanQRImage);
            return true;
        }
        callbackContext.error("qr code not found");
        return true;
    }
}
