package org.libsdl.app;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.Binder;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Process;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.adobe.phonegap.push.PushConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vidyo.GPUImage.GPUImage;
import com.vidyo.GPUImage.GPUImageFilter;
import com.vidyo.GPUImage.GPUImageView;
import com.vidyo.GPUImage.Rotation;
import com.vidyo.VidyoClient.Connector.Connector;
import com.vidyo.VidyoClient.Connector.ConnectorPkg;
import com.vidyo.VidyoClient.Device.Device;
import com.vidyo.VidyoClient.Device.LocalCamera;
import com.vidyo.VidyoClient.Device.LocalMicrophone;
import com.vidyo.VidyoClient.Device.LocalSpeaker;
import com.vidyo.VidyoClient.Device.RemoteCamera;
import com.vidyo.VidyoClient.Device.VideoFrame;
import com.vidyo.VidyoClient.Endpoint.LogRecord;
import com.vidyo.VidyoClient.Endpoint.Participant;
import com.ws.WebSocketClient.WebSocketState;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EventListener;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;
import qe.C0425qx;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class SDLActivity extends Service implements View.OnTouchListener, SensorEventListener, Connector.IConnect, Connector.IRegisterLocalCameraEventListener, Connector.IRegisterRemoteCameraEventListener, Connector.IRegisterLocalCameraFrameListener, Connector.IRegisterRemoteCameraFrameListener, Connector.IRegisterLocalSpeakerEventListener, Connector.IRegisterLocalMicrophoneEventListener, Connector.IRegisterParticipantEventListener, Connector.IRegisterLogEventListener {
    private static boolean ENABLE_TAKEPHOTO = false;
    private static String LOGS_FOLDER = null;
    private static String LOG_FILE = null;
    public static String LOG_TAG = null;
    private static int ORIENTATION_DOWN = 0;
    private static int ORIENTATION_LEFT = 0;
    private static int ORIENTATION_RIGHT = 0;
    private static int ORIENTATION_UP = 0;
    private static int TOOLBAR_BUTTON_HEIGHT = 0;
    private static int TOOLBAR_BUTTON_WIDTH = 0;
    private static int TOOLBAR_HEIGHT = 0;
    private static int TOOLBAR_WIDTH = 0;
    private static int VIDEO_WINDOW_HEIGHT = 0;
    private static int VIDEO_WINDOW_WIDTH = 0;
    private static Sensor accSensor = null;
    private static boolean beautifyEnable = false;
    private static Bitmap bmpAvatar = null;
    private static Bitmap bmpBackground0 = null;
    private static Bitmap bmpBackground1 = null;
    private static ImageButton btnBeautify = null;
    private static ImageButton btnHangup = null;
    private static ImageButton btnMuteCamera = null;
    private static ImageButton btnMuteMicphone = null;
    private static ImageButton btnSignal = null;
    private static ImageButton btnSpeaker = null;
    private static ImageButton btnSwitchCamera = null;
    private static ImageButton btnTakePhoto = null;
    private static ImageButton btnZoomOut = null;
    public static CallEventListener callEventListener = null;
    private static boolean cameraEnable = false;
    private static Connector connector = null;
    private static int currentOrientation = 0;
    private static float degreePerRadian = 0.0f;
    private static Sensor disSensor = null;
    public static boolean frontCamera = false;
    public static boolean is_vidyo_Connected = false;
    public static JSONObject jsonObject = null;
    private static float lastDownX = 0.0f;
    private static float lastDownY = 0.0f;
    private static float lastRawX = 0.0f;
    private static float lastRawY = 0.0f;
    private static float lastX = 0.0f;
    private static float lastY = 0.0f;
    private static ScreenBroadcastReceiver mBroadcastReceiver = null;
    private static float[] mGData = null;
    private static float[] mI = null;
    private static float[] mMData = null;
    private static float[] mOrientation = null;
    private static float[] mR = null;
    private static ScaleGestureDetector mScaleGestureDetector = null;
    private static Sensor magSensor = null;
    private static AbsoluteLayout mainLayout = null;
    private static WindowManager.LayoutParams mainLayoutParams = null;
    private static VideoWindow mainWindow = null;
    private static boolean micphoneEnable = false;
    public static String msgWillBeSent = null;
    private static LocalCamera myLocalCamera = null;
    private static ConcurrentHashMap<String, String> nameURIs = null;
    public static Activity parentActivity = null;
    private static Rotation rotation = null;
    private static int screenHeight = 0;
    private static int screenWidth = 0;
    public static String selfURI = null;
    private static SensorManager sensorManager = null;
    private static boolean singleTouchMoving = false;
    public static SDLActivity singleton = null;
    private static boolean speakerEnable = false;
    private static int stausBarHeight = 0;
    private static TextView textViewLogo = null;
    private static TextView textViewName = null;
    private static TextView textViewStat = null;
    private static TextView textViewTime = null;
    private static long timeBegin = 0;
    private static Timer timerCPU = null;
    private static Timer timerTime = null;
    private static LinearLayout toolbar = null;
    private static LinearLayout toolbar2 = null;
    private static LinearLayout videoLayout = null;
    private static WindowManager.LayoutParams videoLayoutParams = null;
    private static ConcurrentHashMap<String, VideoWindow> videoWindows = null;
    public static C0425qx webSocketClient = null;
    public static boolean webSocketStarted = false;
    private static WindowManager windowManager = null;

    public interface CallEventListener extends EventListener {
        void onMessage(String str);
    }

    public static native void VidyoMobileGetImage(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5, int i6, byte[] bArr4, int i7, int i8, int i9);

    public static native void VidyoMobileSetPortal(String str);

    public static native void VidyoMobileWriteLog(int i, String str);

    public static boolean floatingWindowAuthorized() {
        return false;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IConnect
    public void onSuccess() throws JSONException {
        Log.e(LOG_TAG, "onSuccess");
        is_vidyo_Connected = true;
        singleton.callStartedCallback();
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IConnect
    public void onFailure(Connector.ConnectorFailReason connectorFailReason) throws JSONException {
        Log.e(LOG_TAG, "onFailure " + connectorFailReason.toString());
        is_vidyo_Connected = false;
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("msgtype", "EventOnFailure");
            jSONObject.put(FirebaseAnalytics.Param.CONTENT, connectorFailReason.toString());
            CallEventListener callEventListener2 = callEventListener;
            if (callEventListener2 != null) {
                callEventListener2.onMessage(jSONObject.toString());
            } else {
                Log.e(LOG_TAG, "callEventListener is null. ");
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, "onFailure: " + e.getLocalizedMessage());
        }
        singleton.callEndedCallback();
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IConnect
    public void onDisconnected(Connector.ConnectorDisconnectReason connectorDisconnectReason) throws JSONException {
        Log.e(LOG_TAG, "onDisconnected " + connectorDisconnectReason.toString());
        is_vidyo_Connected = false;
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("msgtype", "EventOnDisconnected");
            jSONObject.put(FirebaseAnalytics.Param.CONTENT, connectorDisconnectReason.toString());
            CallEventListener callEventListener2 = callEventListener;
            if (callEventListener2 != null) {
                callEventListener2.onMessage(jSONObject.toString());
            } else {
                Log.e(LOG_TAG, "callEventListener is null. ");
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, "onDisconnected: " + e.getLocalizedMessage());
        }
        singleton.callEndedCallback();
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLogEventListener
    public void onLog(LogRecord logRecord) {
        Log.e(LOG_TAG, String.format("---------%s %s %s", logRecord.threadName, logRecord.functionName, logRecord.message));
        if (logRecord.message.contains("VidyoConnectorDisconnect_ already disabling")) {
            Log.e(LOG_TAG, "VidyoConnectorDisconnect_ already 12312312");
        }
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalCameraEventListener
    public void onLocalCameraAdded(LocalCamera localCamera) {
        Log.e(LOG_TAG, "onLocalCameraAdded " + localCamera.getName());
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalCameraEventListener
    public void onLocalCameraRemoved(LocalCamera localCamera) {
        Log.e(LOG_TAG, "onLocalCameraRemoved");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalCameraEventListener
    public void onLocalCameraSelected(LocalCamera localCamera) {
        Log.e(LOG_TAG, "onLocalCameraSelected");
        LocalCamera localCamera2 = myLocalCamera;
        if (localCamera2 != null) {
            connector.unregisterLocalCameraFrameListener(localCamera2);
        }
        myLocalCamera = localCamera;
        localCamera.setMaxConstraint(640, 480, 20L);
        myLocalCamera.setPreviewLabel("");
        connector.registerLocalCameraFrameListener(singleton, myLocalCamera, 640, 480, 0L);
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (SDLActivity.this.getUserWindow(SDLActivity.selfURI, "video") == null) {
                    SDLActivity.this.addUserWindow(SDLActivity.selfURI, SDLActivity.selfURI, "video", SDLActivity.selfURI);
                }
            }
        });
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalCameraEventListener
    public void onLocalCameraStateUpdated(LocalCamera localCamera, Device.DeviceState deviceState) {
        Log.e(LOG_TAG, "onLocalCameraStateUpdated");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterRemoteCameraEventListener
    public void onRemoteCameraAdded(RemoteCamera remoteCamera, final Participant participant) {
        Log.e(LOG_TAG, "onRemoteCameraAdded " + participant.getId());
        connector.registerRemoteCameraFrameListener(singleton, remoteCamera, 640, 480, 0L);
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.2
            @Override // java.lang.Runnable
            public void run() {
                if (SDLActivity.this.getUserWindow(participant.getId(), "video") == null) {
                    SDLActivity.this.addUserWindow(participant.getId(), participant.getName(), "video", SDLActivity.selfURI);
                }
            }
        });
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterRemoteCameraEventListener
    public void onRemoteCameraRemoved(RemoteCamera remoteCamera, final Participant participant) {
        Log.e(LOG_TAG, "onRemoteCameraRemoved " + remoteCamera.getId());
        connector.unregisterRemoteCameraFrameListener(remoteCamera);
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.3
            @Override // java.lang.Runnable
            public void run() {
                SDLActivity.this.removeUserWindow(participant.getId(), "video");
            }
        });
    }

    public void onVideoFrame(final String str, VideoFrame videoFrame) {
        try {
            final int width = videoFrame.getWidth();
            final int height = videoFrame.getHeight();
            final byte[] bArr = new byte[width * height * 2];
            byte[] dataY = videoFrame.getDataY();
            byte[] dataCb = videoFrame.getDataCb();
            byte[] dataCr = videoFrame.getDataCr();
            VidyoMobileGetImage(dataY, videoFrame.getOffsetY(), videoFrame.getPitchY(), dataCb, videoFrame.getOffsetCb(), videoFrame.getPitchCb(), dataCr, videoFrame.getOffsetCr(), videoFrame.getPitchCr(), bArr, width * 2, width, height);
            parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    VideoWindow userWindow;
                    if (SDLActivity.singleton == null || (userWindow = SDLActivity.singleton.getUserWindow(str, "video")) == null) {
                        return;
                    }
                    userWindow.validateBitmap(width, height);
                    userWindow.bitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                    userWindow.updateImage();
                }
            });
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalCameraFrameListener
    public void onLocalCameraFrame(LocalCamera localCamera, VideoFrame videoFrame) {
        onVideoFrame(selfURI, videoFrame);
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterRemoteCameraFrameListener
    public void onRemoteCameraFrame(RemoteCamera remoteCamera, Participant participant, VideoFrame videoFrame) {
        onVideoFrame(participant.getId(), videoFrame);
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterRemoteCameraEventListener
    public void onRemoteCameraStateUpdated(RemoteCamera remoteCamera, Participant participant, Device.DeviceState deviceState) {
        Log.e(LOG_TAG, "onRemoteCameraStateUpdated");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalSpeakerEventListener
    public void onLocalSpeakerAdded(LocalSpeaker localSpeaker) {
        Log.e(LOG_TAG, "onLocalSpeakerAdded");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalSpeakerEventListener
    public void onLocalSpeakerRemoved(LocalSpeaker localSpeaker) {
        Log.e(LOG_TAG, "onLocalSpeakerRemoved");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalSpeakerEventListener
    public void onLocalSpeakerSelected(LocalSpeaker localSpeaker) {
        Log.e(LOG_TAG, "onLocalSpeakerSelected");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalSpeakerEventListener
    public void onLocalSpeakerStateUpdated(LocalSpeaker localSpeaker, Device.DeviceState deviceState) {
        Log.e(LOG_TAG, "onLocalSpeakerStateUpdated");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalMicrophoneEventListener
    public void onLocalMicrophoneAdded(LocalMicrophone localMicrophone) {
        Log.e(LOG_TAG, "onLocalMicrophoneAdded");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalMicrophoneEventListener
    public void onLocalMicrophoneRemoved(LocalMicrophone localMicrophone) {
        Log.e(LOG_TAG, "onLocalMicrophoneRemoved");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalMicrophoneEventListener
    public void onLocalMicrophoneSelected(LocalMicrophone localMicrophone) {
        Log.e(LOG_TAG, "onLocalMicrophoneSelected");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterLocalMicrophoneEventListener
    public void onLocalMicrophoneStateUpdated(LocalMicrophone localMicrophone, Device.DeviceState deviceState) {
        Log.e(LOG_TAG, "onLocalMicrophoneStateUpdated");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterParticipantEventListener
    public void onParticipantJoined(Participant participant) {
        Log.e(LOG_TAG, "onParticipantJoined " + participant.getId() + " " + participant.getName());
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterParticipantEventListener
    public void onParticipantLeft(Participant participant) {
        Log.e(LOG_TAG, "onParticipantLeft " + participant.getId() + " " + participant.getName());
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterParticipantEventListener
    public void onDynamicParticipantChanged(ArrayList<Participant> arrayList) {
        Log.e(LOG_TAG, "onDynamicParticipantChanged");
    }

    @Override // com.vidyo.VidyoClient.Connector.Connector.IRegisterParticipantEventListener
    public void onLoudestParticipantChanged(Participant participant, boolean z) {
        Log.e(LOG_TAG, "onLoudestParticipantChanged");
    }

    public class VideoWindow {
        private GPUImageView imageView;
        private TextView textView;
        private String uri = null;
        private String name = null;
        private String type = null;
        private Bitmap bitmap = null;
        private Bitmap avatar = null;
        private ViewGroup parent = null;
        private boolean resetImage = true;
        private float scale = 1.0f;

        public void updateName() {
        }

        public VideoWindow(Context context) {
            this.imageView = new GPUImageView(context);
            this.textView = new TextView(context);
        }

        public void setSmallBitmap() {
            if (this.imageView == null) {
                return;
            }
            this.avatar = SDLActivity.bmpAvatar;
            this.bitmap = BitmapFactory.decodeResource(SDLActivity.this.getResources(), R.drawable.avatar);
            this.imageView.setScaleType(GPUImage.ScaleType.CENTER_CROP);
            if (this == SDLActivity.mainWindow) {
                if (SDLActivity.mainLayoutParams.width == SDLActivity.VIDEO_WINDOW_WIDTH) {
                    this.imageView.setImage(SDLActivity.makeRoundCorner(SDLActivity.bmpBackground0));
                } else {
                    this.imageView.setImage(SDLActivity.makeRoundCorner(SDLActivity.bmpBackground1));
                }
            } else {
                this.imageView.setImage(this.avatar);
            }
            this.resetImage = true;
        }

        public void setBigBitmap() {
            if (this.imageView == null) {
                return;
            }
            this.avatar = SDLActivity.bmpBackground1;
            this.bitmap = BitmapFactory.decodeResource(SDLActivity.this.getResources(), R.drawable.voice_call_background_1);
            this.imageView.setScaleType(GPUImage.ScaleType.CENTER_CROP);
            this.imageView.setImage(this.avatar);
            this.resetImage = true;
        }

        public void validateBitmap(int i, int i2) {
            if (this.imageView == null) {
                return;
            }
            Bitmap bitmap = this.bitmap;
            if (bitmap == null || bitmap.getWidth() != i || this.bitmap.getHeight() != i2 || this.bitmap.isRecycled()) {
                this.bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
                this.imageView.getGPUImage().deleteImage();
                if ("app".equals(this.type)) {
                    this.imageView.setScaleType(GPUImage.ScaleType.CENTER_INSIDE);
                } else {
                    this.imageView.setScaleType(GPUImage.ScaleType.CENTER_CROP);
                }
            }
            if (this.resetImage) {
                this.resetImage = false;
                if ("app".equals(this.type)) {
                    this.imageView.setScaleType(GPUImage.ScaleType.CENTER_INSIDE);
                } else {
                    this.imageView.setScaleType(GPUImage.ScaleType.CENTER_CROP);
                }
            }
        }

        public boolean pointInView(float f) {
            GPUImageView gPUImageView = this.imageView;
            return gPUImageView != null && f >= gPUImageView.getX() && f <= ((float) this.imageView.getRight());
        }

        public void updateImage() {
            Bitmap bitmap;
            if (this.imageView == null || (bitmap = this.bitmap) == null || bitmap.isRecycled()) {
                return;
            }
            if ("app".equals(this.type)) {
                this.imageView.setScaleType(GPUImage.ScaleType.CENTER_INSIDE);
            } else {
                this.imageView.setScaleType(GPUImage.ScaleType.CENTER_CROP);
            }
            this.imageView.setImage(this.bitmap);
        }

        public void updateBackgroundColor(int i) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null) {
                gPUImageView.updateBackgroundColor(i);
            }
        }

        public void setParent(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView == null || gPUImageView.getParent() != null) {
                return;
            }
            this.parent = viewGroup;
            viewGroup.addView(this.imageView, layoutParams);
        }

        public void updateLayout(ViewGroup.LayoutParams layoutParams) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView == null || gPUImageView.getParent() == null) {
                return;
            }
            this.parent.updateViewLayout(this.imageView, layoutParams);
        }

        public void updateRotation(Rotation rotation) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null) {
                gPUImageView.setRotation(rotation);
            }
        }

        public void updateScale(float f) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView == null) {
                return;
            }
            if (f == 0.0f) {
                gPUImageView.updateScale(1.0f, 1.0f);
                this.scale = 1.0f;
            } else {
                float f2 = this.scale * f;
                this.scale = f2;
                gPUImageView.updateScale(f2, f);
            }
        }

        public void updateFocus(float f, float f2) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null) {
                gPUImageView.updateFocus(f, f2);
            }
        }

        public void updatePosition(int i, int i2) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView == null || this.scale <= 1.0f) {
                return;
            }
            gPUImageView.updatePosition(i, i2);
        }

        public void updateBorder(boolean z) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null) {
                gPUImageView.updateBorder(z);
            }
        }

        public void setFilter(GPUImageFilter gPUImageFilter) {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null) {
                gPUImageView.setFilter(gPUImageFilter);
            }
        }

        public void resizeWindow() {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView == null) {
                return;
            }
            gPUImageView.updatePosition(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }

        public void closeWindow() {
            GPUImageView gPUImageView = this.imageView;
            if (gPUImageView != null && gPUImageView.getParent() != null) {
                this.parent.removeView(this.imageView);
            }
            Bitmap bitmap = this.bitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.bitmap.recycle();
            }
            this.uri = null;
            this.name = null;
            this.type = null;
            this.bitmap = null;
            this.avatar = null;
            this.parent = null;
            this.imageView = null;
        }
    }

    public class ScreenBroadcastReceiver extends BroadcastReceiver {
        private ScreenBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws InterruptedException {
            try {
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_SCREEN_OFF");
                } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_SCREEN_ON");
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_USER_PRESENT");
                } else if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_CLOSE_SYSTEM_DIALOGS");
                    SDLActivity.zoomOutWindow();
                } else if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_ACL_CONNECTED");
                    Thread.sleep(2000L);
                    SDLActivity.setSpeakerOn(false);
                } else if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(action)) {
                    Log.e(SDLActivity.LOG_TAG, "ACTION_ACL_DISCONNECTED");
                    SDLActivity.setSpeakerOn(true);
                }
            } catch (Exception e) {
                Log.e(SDLActivity.LOG_TAG, e.toString());
            }
        }
    }

    static {
        android.util.Log.e("VidyoMobile", "loadLibrary *.so");
        System.loadLibrary("ndkVidyoSample");
        System.loadLibrary("bctoolbox");
        System.loadLibrary("gnustl_shared");
        System.loadLibrary("ortp");
        System.loadLibrary("mediastreamer_base");
        System.loadLibrary("mediastreamer_voip");
        System.loadLibrary("mswebrtc");
        System.loadLibrary("linphone");
        LOG_TAG = "VidyoMobile";
        singleton = null;
        parentActivity = null;
        callEventListener = null;
        jsonObject = null;
        webSocketClient = null;
        webSocketStarted = false;
        msgWillBeSent = null;
        selfURI = "";
        connector = null;
        myLocalCamera = null;
        is_vidyo_Connected = false;
        VIDEO_WINDOW_WIDTH = 0;
        VIDEO_WINDOW_HEIGHT = 0;
        TOOLBAR_WIDTH = 0;
        TOOLBAR_HEIGHT = 0;
        TOOLBAR_BUTTON_WIDTH = 0;
        TOOLBAR_BUTTON_HEIGHT = 0;
        ENABLE_TAKEPHOTO = false;
        singleTouchMoving = false;
        lastX = 40.0f;
        lastY = 110.0f;
        lastRawX = 0.0f;
        lastRawY = 0.0f;
        lastDownX = 0.0f;
        lastDownY = 0.0f;
        bmpAvatar = null;
        bmpBackground0 = null;
        bmpBackground1 = null;
        videoWindows = new ConcurrentHashMap<>();
        nameURIs = new ConcurrentHashMap<>();
        mainWindow = null;
        mainLayout = null;
        toolbar = null;
        toolbar2 = null;
        videoLayout = null;
        windowManager = null;
        mainLayoutParams = null;
        videoLayoutParams = null;
        speakerEnable = true;
        micphoneEnable = true;
        cameraEnable = true;
        beautifyEnable = false;
        frontCamera = true;
        mScaleGestureDetector = null;
        sensorManager = null;
        accSensor = null;
        magSensor = null;
        disSensor = null;
        rotation = Rotation.NORMAL;
        currentOrientation = 0;
        ORIENTATION_UP = 0;
        ORIENTATION_DOWN = 1;
        ORIENTATION_LEFT = 2;
        ORIENTATION_RIGHT = 3;
        degreePerRadian = 57.29578f;
        mGData = new float[3];
        mMData = new float[3];
        mR = new float[16];
        mI = new float[16];
        mOrientation = new float[3];
        LOGS_FOLDER = "VidyoConnectorLogs";
        LOG_FILE = "VidyoConnectorLog.log";
    }

    private void createToolbar() {
        Log.e(LOG_TAG, "createToolbar");
        cameraEnable = jsonObject.optInt("mutecamera", 0) == 0;
        speakerEnable = true;
        micphoneEnable = true;
        beautifyEnable = false;
        toolbar = new LinearLayout(this);
        toolbar2 = new LinearLayout(this);
        btnSpeaker = new ImageButton(this);
        btnMuteMicphone = new ImageButton(this);
        btnMuteCamera = new ImageButton(this);
        btnSwitchCamera = new ImageButton(this);
        btnTakePhoto = new ImageButton(this);
        btnHangup = new ImageButton(this);
        btnSpeaker.setBackgroundResource(R.drawable.speaker_1);
        btnMuteMicphone.setBackgroundResource(R.drawable.mute_0);
        btnMuteCamera.setBackgroundResource(R.drawable.enable_camera_1);
        btnSwitchCamera.setBackgroundResource(R.drawable.switch_camera);
        btnTakePhoto.setBackgroundResource(R.drawable.takephoto);
        btnHangup.setBackgroundResource(R.drawable.hangup);
        toolbar.setOrientation(0);
        toolbar.setBackgroundColor(ViewCompat.MEASURED_SIZE_MASK);
        toolbar.setGravity(17);
        toolbar2.setOrientation(0);
        toolbar2.setBackgroundColor(ViewCompat.MEASURED_SIZE_MASK);
        toolbar2.setGravity(17);
        mainLayout.addView(toolbar, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, 0));
        mainLayout.addView(toolbar2, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, 0));
        if (ENABLE_TAKEPHOTO) {
            btnTakePhoto.setVisibility(0);
        } else {
            btnTakePhoto.setVisibility(8);
        }
        btnSpeaker.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SDLActivity.speakerEnable = !SDLActivity.speakerEnable;
                SDLActivity.updateAudioDevice();
                SDLActivity.layoutToolbar();
                if (SDLActivity.connector != null) {
                    SDLActivity.connector.setSpeakerPrivacy(!SDLActivity.speakerEnable);
                }
            }
        });
        btnMuteMicphone.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SDLActivity.micphoneEnable = !SDLActivity.micphoneEnable;
                SDLActivity.layoutToolbar();
                if (SDLActivity.connector != null) {
                    SDLActivity.connector.setMicrophonePrivacy(!SDLActivity.micphoneEnable);
                }
            }
        });
        btnMuteCamera.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SDLActivity.cameraEnable = !SDLActivity.cameraEnable;
                SDLActivity.layoutToolbar();
                if (SDLActivity.connector != null) {
                    SDLActivity.connector.setCameraPrivacy(!SDLActivity.cameraEnable);
                }
            }
        });
        btnSwitchCamera.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!SDLActivity.cameraEnable || SDLActivity.connector == null) {
                    return;
                }
                SDLActivity.frontCamera = !SDLActivity.frontCamera;
                SDLActivity.connector.cycleCamera();
            }
        });
        btnTakePhoto.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                try {
                    if (SDLActivity.callEventListener != null) {
                        JSONObject jSONObject = new JSONObject("{}");
                        jSONObject.put("msgtype", "EventPhoto");
                        jSONObject.put(FirebaseAnalytics.Param.CONTENT, SDLActivity.TakePhoto());
                        SDLActivity.callEventListener.onMessage(jSONObject.toString());
                    }
                } catch (Exception e) {
                    Log.e(SDLActivity.LOG_TAG, e.toString());
                }
            }
        });
        btnHangup.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SDLActivity.hideToolbar();
                SDLActivity.closeWindow();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void layoutToolbar() {
        if (btnSpeaker == null) {
            return;
        }
        Log.e(LOG_TAG, "layoutToolbar");
        if (speakerEnable) {
            btnSpeaker.setBackgroundResource(R.drawable.speaker_1);
        } else {
            btnSpeaker.setBackgroundResource(R.drawable.speaker_0);
        }
        if (micphoneEnable) {
            btnMuteMicphone.setBackgroundResource(R.drawable.mute_0);
        } else {
            btnMuteMicphone.setBackgroundResource(R.drawable.mute_1);
        }
        if (cameraEnable) {
            btnMuteCamera.setBackgroundResource(R.drawable.enable_camera_1);
        } else {
            btnMuteCamera.setBackgroundResource(R.drawable.enable_camera_0);
        }
        TOOLBAR_WIDTH = screenWidth;
        TOOLBAR_HEIGHT = TOOLBAR_BUTTON_HEIGHT;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(TOOLBAR_BUTTON_WIDTH, TOOLBAR_BUTTON_HEIGHT);
        layoutParams.setMargins(10, 10, 10, 10);
        toolbar.removeView(btnSpeaker);
        toolbar.removeView(btnMuteMicphone);
        toolbar.removeView(btnMuteCamera);
        toolbar.removeView(btnSwitchCamera);
        toolbar.removeView(btnTakePhoto);
        toolbar2.removeView(btnHangup);
        mainLayout.removeView(textViewTime);
        mainLayout.removeView(btnZoomOut);
        mainLayout.addView(textViewTime, new AbsoluteLayout.LayoutParams(screenWidth, 80, 0, stausBarHeight + 80));
        mainLayout.addView(btnZoomOut, new AbsoluteLayout.LayoutParams(TOOLBAR_BUTTON_WIDTH, TOOLBAR_BUTTON_HEIGHT, (screenWidth - r5) - 30, stausBarHeight + 10));
        int i = currentOrientation;
        if (i == ORIENTATION_UP) {
            btnSpeaker.setRotation(0.0f);
            btnMuteMicphone.setRotation(0.0f);
            btnMuteCamera.setRotation(0.0f);
            btnSwitchCamera.setRotation(0.0f);
            btnTakePhoto.setRotation(0.0f);
            btnHangup.setRotation(0.0f);
            toolbar.addView(btnSpeaker, layoutParams);
            toolbar.addView(btnMuteMicphone, layoutParams);
            toolbar.addView(btnMuteCamera, layoutParams);
            toolbar.addView(btnSwitchCamera, layoutParams);
            toolbar.addView(btnTakePhoto, layoutParams);
            toolbar.setOrientation(0);
            toolbar2.addView(btnHangup, layoutParams);
            toolbar2.setOrientation(0);
            if (screenHeight < screenWidth) {
                mainLayout.updateViewLayout(toolbar, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, (screenHeight - VIDEO_WINDOW_HEIGHT) - 200));
                mainLayout.updateViewLayout(toolbar2, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, (screenHeight - VIDEO_WINDOW_HEIGHT) - 100));
                return;
            } else {
                mainLayout.updateViewLayout(toolbar, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, (screenHeight - VIDEO_WINDOW_HEIGHT) - 500));
                mainLayout.updateViewLayout(toolbar2, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, (screenHeight - VIDEO_WINDOW_HEIGHT) - 300));
                return;
            }
        }
        if (i == ORIENTATION_DOWN) {
            btnSpeaker.setRotation(0.0f);
            btnMuteMicphone.setRotation(0.0f);
            btnMuteCamera.setRotation(0.0f);
            btnSwitchCamera.setRotation(0.0f);
            btnTakePhoto.setRotation(0.0f);
            btnHangup.setRotation(0.0f);
            toolbar.addView(btnSpeaker, layoutParams);
            toolbar.addView(btnMuteMicphone, layoutParams);
            toolbar.addView(btnMuteCamera, layoutParams);
            toolbar.addView(btnSwitchCamera, layoutParams);
            toolbar.addView(btnTakePhoto, layoutParams);
            toolbar.setOrientation(0);
            toolbar2.addView(btnHangup, layoutParams);
            toolbar2.setOrientation(0);
            mainLayout.updateViewLayout(toolbar, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, 600));
            mainLayout.updateViewLayout(toolbar2, new AbsoluteLayout.LayoutParams(TOOLBAR_WIDTH, TOOLBAR_HEIGHT, 0, 800));
            return;
        }
        if (i == ORIENTATION_LEFT) {
            btnSpeaker.setRotation(270.0f);
            btnMuteMicphone.setRotation(270.0f);
            btnMuteCamera.setRotation(270.0f);
            btnSwitchCamera.setRotation(270.0f);
            btnTakePhoto.setRotation(270.0f);
            btnHangup.setRotation(270.0f);
            toolbar.addView(btnTakePhoto, layoutParams);
            toolbar.addView(btnSwitchCamera, layoutParams);
            toolbar.addView(btnMuteCamera, layoutParams);
            toolbar.addView(btnMuteMicphone, layoutParams);
            toolbar.addView(btnSpeaker, layoutParams);
            toolbar.setOrientation(1);
            toolbar2.addView(btnHangup, layoutParams);
            toolbar2.setOrientation(1);
            AbsoluteLayout absoluteLayout = mainLayout;
            LinearLayout linearLayout = toolbar;
            int i2 = TOOLBAR_HEIGHT;
            int i3 = TOOLBAR_WIDTH;
            int i4 = screenWidth;
            absoluteLayout.updateViewLayout(linearLayout, new AbsoluteLayout.LayoutParams(i2, i3, i4 - 600, (screenHeight - i4) / 2));
            AbsoluteLayout absoluteLayout2 = mainLayout;
            LinearLayout linearLayout2 = toolbar2;
            int i5 = TOOLBAR_HEIGHT;
            int i6 = TOOLBAR_WIDTH;
            int i7 = screenWidth;
            absoluteLayout2.updateViewLayout(linearLayout2, new AbsoluteLayout.LayoutParams(i5, i6, i7 - 400, (screenHeight - i7) / 2));
            return;
        }
        if (i == ORIENTATION_RIGHT) {
            btnSpeaker.setRotation(90.0f);
            btnMuteMicphone.setRotation(90.0f);
            btnMuteCamera.setRotation(90.0f);
            btnSwitchCamera.setRotation(90.0f);
            btnTakePhoto.setRotation(90.0f);
            btnHangup.setRotation(90.0f);
            toolbar.addView(btnSpeaker, layoutParams);
            toolbar.addView(btnMuteMicphone, layoutParams);
            toolbar.addView(btnMuteCamera, layoutParams);
            toolbar.addView(btnSwitchCamera, layoutParams);
            toolbar.addView(btnTakePhoto, layoutParams);
            toolbar.setOrientation(1);
            toolbar2.addView(btnHangup, layoutParams);
            toolbar2.setOrientation(1);
            mainLayout.updateViewLayout(toolbar, new AbsoluteLayout.LayoutParams(TOOLBAR_HEIGHT, TOOLBAR_WIDTH, 350, (screenHeight - screenWidth) / 2));
            mainLayout.updateViewLayout(toolbar2, new AbsoluteLayout.LayoutParams(TOOLBAR_HEIGHT, TOOLBAR_WIDTH, 150, (screenHeight - screenWidth) / 2));
        }
    }

    private static void switchToolbar() {
        if (toolbar == null) {
            return;
        }
        Log.e(LOG_TAG, "switchToolbar");
        if (toolbar.getVisibility() != 0) {
            showToolbar();
        } else {
            hideToolbar();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showToolbar() {
        if (toolbar == null) {
            return;
        }
        Log.e(LOG_TAG, "showToolbar");
        layoutToolbar();
        btnZoomOut.setVisibility(0);
        btnSignal.setVisibility(0);
        textViewStat.setVisibility(0);
        textViewTime.setVisibility(0);
        textViewName.setVisibility(0);
        toolbar.setVisibility(0);
        toolbar2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hideToolbar() {
        if (toolbar == null) {
            return;
        }
        Log.e(LOG_TAG, "hideToolbar");
        btnZoomOut.setVisibility(8);
        btnSignal.setVisibility(8);
        textViewStat.setVisibility(8);
        textViewTime.setVisibility(8);
        textViewName.setVisibility(8);
        toolbar.setVisibility(8);
        toolbar2.setVisibility(8);
    }

    private void createStatView() {
        Log.e(LOG_TAG, "createStatView");
        TextView textView = new TextView(this);
        textViewStat = textView;
        textView.setMaxLines(3);
        textViewStat.setTextSize(11.0f);
        textViewStat.setTextColor(-1);
        textViewStat.setTextAlignment(2);
        ImageButton imageButton = new ImageButton(this);
        btnZoomOut = imageButton;
        imageButton.setBackgroundResource(R.drawable.zoom_out);
        btnZoomOut.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws JSONException {
                SDLActivity.hideToolbar();
                SDLActivity.zoomOutWindow();
            }
        });
        ImageButton imageButton2 = new ImageButton(this);
        btnSignal = imageButton2;
        imageButton2.setBackgroundResource(R.drawable.signal_5);
        mainLayout.addView(btnSignal, new AbsoluteLayout.LayoutParams(TOOLBAR_BUTTON_WIDTH, TOOLBAR_BUTTON_HEIGHT, 0, stausBarHeight + 10));
        AbsoluteLayout absoluteLayout = mainLayout;
        TextView textView2 = textViewStat;
        int i = TOOLBAR_BUTTON_WIDTH;
        absoluteLayout.addView(textView2, new AbsoluteLayout.LayoutParams(i, TOOLBAR_BUTTON_HEIGHT, i, stausBarHeight + 10));
        mainLayout.addView(btnZoomOut, new AbsoluteLayout.LayoutParams(TOOLBAR_BUTTON_WIDTH, TOOLBAR_BUTTON_HEIGHT, (screenWidth - r3) - 30, stausBarHeight + 10));
    }

    private void createNameView() {
        Log.e(LOG_TAG, "createNameView");
        TextView textView = new TextView(this);
        textViewName = textView;
        textView.setTextSize(20.0f);
        textViewName.setTextColor(-1);
        textViewName.setTextAlignment(4);
        mainLayout.addView(textViewName, new AbsoluteLayout.LayoutParams(screenWidth, 80, 0, stausBarHeight));
    }

    private void createTimeView() {
        Log.e(LOG_TAG, "createTimeView");
        TextView textView = new TextView(this);
        textViewTime = textView;
        textView.setText("00:00:00");
        textViewTime.setTextSize(20.0f);
        textViewTime.setTextColor(-1);
        textViewTime.setTextAlignment(4);
        mainLayout.addView(textViewTime, new AbsoluteLayout.LayoutParams(screenWidth, 80, 0, stausBarHeight + 80));
        TextView textView2 = new TextView(this);
        textViewLogo = textView2;
        mainLayout.addView(textView2, new AbsoluteLayout.LayoutParams(screenWidth, 160, 0, stausBarHeight + 160));
    }

    private void createTimer() {
        Log.e(LOG_TAG, "createTimer");
        timerTime = new Timer(true);
        timerCPU = new Timer(true);
        TimerTask timerTask = new TimerTask() { // from class: org.libsdl.app.SDLActivity.12
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (SDLActivity.parentActivity == null) {
                    return;
                }
                SDLActivity.parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SDLActivity.textViewTime.setText(SDLActivity.formatTime(SDLActivity.timeBegin));
                    }
                });
            }
        };
        new TimerTask() { // from class: org.libsdl.app.SDLActivity.13
            private String statinfo = "";
            private String cpuinfo = "0";

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() throws InterruptedException {
                if (SDLActivity.parentActivity == null) {
                    return;
                }
                String cpuUsage = SDLActivity.getCpuUsage();
                if (cpuUsage.length() > 1) {
                    this.cpuinfo = cpuUsage;
                }
                this.statinfo = this.cpuinfo + "%";
                Log.e(SDLActivity.LOG_TAG, this.statinfo.replace(IOUtils.LINE_SEPARATOR_UNIX, "\t"));
                SDLActivity.parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SDLActivity.textViewStat.setText(AnonymousClass13.this.statinfo);
                    }
                });
            }
        };
        timeBegin = System.currentTimeMillis() / 1000;
        timerTime.schedule(timerTask, 0L, 1000L);
    }

    private void createSensorManager() {
        Log.e(LOG_TAG, "createSensorManager");
        SensorManager sensorManager2 = (SensorManager) parentActivity.getSystemService("sensor");
        sensorManager = sensorManager2;
        accSensor = sensorManager2.getDefaultSensor(1);
        magSensor = sensorManager.getDefaultSensor(2);
        disSensor = sensorManager.getDefaultSensor(8);
        sensorManager.registerListener(singleton, accSensor, 3);
        sensorManager.registerListener(singleton, magSensor, 3);
        sensorManager.registerListener(singleton, disSensor, 3);
    }

    private void createBroadcastReceiver() {
        Log.e(LOG_TAG, "createBroadcastReceiver");
        mBroadcastReceiver = new ScreenBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        if (Build.VERSION.SDK_INT >= 33) {
            parentActivity.registerReceiver(mBroadcastReceiver, intentFilter, 2);
        } else {
            parentActivity.registerReceiver(mBroadcastReceiver, intentFilter);
        }
    }

    private void createVideoLayout() {
        Log.e(LOG_TAG, "createVideoLayout");
        LinearLayout linearLayout = new LinearLayout(this);
        videoLayout = linearLayout;
        linearLayout.setOnTouchListener(this);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        videoLayoutParams = layoutParams;
        layoutParams.type = floatingWindowAuthorized() ? 2002 : 2;
        videoLayoutParams.flags = 392;
        videoLayoutParams.screenOrientation = 1;
        videoLayoutParams.gravity = 51;
        videoLayoutParams.x = 20;
        videoLayoutParams.y = screenHeight - VIDEO_WINDOW_HEIGHT;
        videoLayoutParams.width = VIDEO_WINDOW_WIDTH * 4;
        videoLayoutParams.height = VIDEO_WINDOW_HEIGHT;
        windowManager.addView(videoLayout, videoLayoutParams);
        videoLayout.setVisibility(8);
    }

    private void createMainLayout() {
        Log.e(LOG_TAG, "createMainLayout " + floatingWindowAuthorized());
        WindowManager windowManager2 = (WindowManager) parentActivity.getSystemService("window");
        windowManager = windowManager2;
        Display defaultDisplay = windowManager2.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        screenWidth = displayMetrics.widthPixels;
        screenHeight = displayMetrics.heightPixels;
        VIDEO_WINDOW_WIDTH = 300;
        VIDEO_WINDOW_HEIGHT = 400;
        TOOLBAR_BUTTON_WIDTH = 150;
        TOOLBAR_BUTTON_HEIGHT = 150;
        if (screenWidth < 1080) {
            TOOLBAR_BUTTON_WIDTH = 150 / 2;
            TOOLBAR_BUTTON_HEIGHT = 150 / 2;
            VIDEO_WINDOW_WIDTH = 300 / 2;
            VIDEO_WINDOW_HEIGHT = 400 / 2;
        }
        stausBarHeight = 100;
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", PushConstants.ANDROID);
        if (identifier > 0) {
            stausBarHeight = getResources().getDimensionPixelSize(identifier);
        }
        bmpAvatar = BitmapFactory.decodeResource(getResources(), R.drawable.avatar);
        bmpBackground0 = BitmapFactory.decodeResource(getResources(), R.drawable.voice_call_background_0);
        bmpBackground1 = BitmapFactory.decodeResource(getResources(), R.drawable.voice_call_background_1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        mainLayoutParams = layoutParams;
        layoutParams.type = floatingWindowAuthorized() ? 2002 : 2;
        mainLayoutParams.flags = 392;
        mainLayoutParams.screenOrientation = 1;
        mainLayoutParams.gravity = 51;
        mainLayoutParams.x = 0;
        mainLayoutParams.y = 0;
        mainLayoutParams.width = screenWidth;
        mainLayoutParams.height = screenHeight;
        AbsoluteLayout absoluteLayout = new AbsoluteLayout(this);
        mainLayout = absoluteLayout;
        absoluteLayout.setOnTouchListener(this);
        windowManager.addView(mainLayout, mainLayoutParams);
        VideoWindow videoWindow = new VideoWindow(this);
        mainWindow = videoWindow;
        videoWindow.setParent(mainLayout, new FrameLayout.LayoutParams(screenWidth, screenHeight));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUserWindow(String str, String str2, String str3, String str4) {
        if (singleton == null) {
            return;
        }
        selfURI = str4;
        if (str3.equals("app")) {
            if (mainWindow.uri.equals(str)) {
                str2 = mainWindow.name;
            } else {
                Iterator<VideoWindow> it2 = videoWindows.values().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    VideoWindow next = it2.next();
                    if (next.uri.equals(str)) {
                        str2 = next.name;
                        break;
                    }
                }
            }
        }
        Log.e(LOG_TAG, "addUserWindow " + str + " " + str2 + " " + str3 + " " + str4);
        if (mainWindow.uri == null) {
            mainWindow.uri = str;
            mainWindow.name = str2;
            mainWindow.type = str3;
            mainWindow.resetImage = true;
            mainWindow.updateName();
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(VIDEO_WINDOW_WIDTH, VIDEO_WINDOW_HEIGHT);
        layoutParams.setMargins(20, 60, 0, 0);
        VideoWindow videoWindow = new VideoWindow(singleton);
        videoWindow.uri = str;
        videoWindow.name = str2;
        videoWindow.type = str3;
        videoWindow.resetImage = true;
        videoWindow.setSmallBitmap();
        videoWindow.setParent(videoLayout, layoutParams);
        videoWindow.updateName();
        videoWindows.put(str + str3, videoWindow);
        nameURIs.put(str2, str);
        if (mainLayoutParams.width > VIDEO_WINDOW_WIDTH) {
            videoLayout.setVisibility(0);
        }
        if (str.equals(str4)) {
            return;
        }
        setFocusUserWindow(videoWindow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeUserWindow(String str, String str2) {
        if (singleton == null || parentActivity == null) {
            return;
        }
        if ((str + str2).equals(mainWindow.uri + mainWindow.type)) {
            if (videoWindows.values().size() > 0) {
                VideoWindow videoWindow = (VideoWindow) videoWindows.values().toArray()[0];
                setFocusUserWindow(videoWindow);
                removeUserWindow(videoWindow.uri, videoWindow.type);
                return;
            }
            return;
        }
        VideoWindow videoWindow2 = videoWindows.get(str + str2);
        if (videoWindow2 != null) {
            Log.e(LOG_TAG, "removeUserWindow " + str + " " + str2);
            videoWindow2.closeWindow();
            videoWindows.remove(str + str2);
            windowManager.removeViewImmediate(videoLayout);
            windowManager.addView(videoLayout, videoLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoWindow getUserWindow(String str, String str2) {
        if (singleton != null && str != null && str2 != null) {
            if ((str + str2).equals(mainWindow.uri + mainWindow.type)) {
                return mainWindow;
            }
            return videoWindows.get(str + str2);
        }
        return null;
    }

    private void updateUserWindow(String str, String str2) {
        if (singleton == null) {
            return;
        }
        Log.e(LOG_TAG, "updateUserWindow");
        if ((str + str2).equals(mainWindow.uri + mainWindow.type)) {
            if (mainLayoutParams.width > VIDEO_WINDOW_WIDTH) {
                mainWindow.setBigBitmap();
                return;
            } else {
                mainWindow.setSmallBitmap();
                return;
            }
        }
        VideoWindow videoWindow = videoWindows.get(str + str2);
        if (videoWindow != null) {
            videoWindow.setSmallBitmap();
        }
    }

    public class setFocusUserHandler implements Runnable {
        public VideoWindow window;

        private setFocusUserHandler() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDLActivity.singleton == null) {
                return;
            }
            try {
                Log.e(SDLActivity.LOG_TAG, "setFocusUserWindow " + this.window.name);
                SDLActivity.videoWindows.remove(this.window.uri + this.window.type);
                String str = SDLActivity.mainWindow.uri;
                SDLActivity.mainWindow.uri = this.window.uri;
                this.window.uri = str;
                String str2 = SDLActivity.mainWindow.name;
                SDLActivity.mainWindow.name = this.window.name;
                this.window.name = str2;
                String str3 = SDLActivity.mainWindow.type;
                SDLActivity.mainWindow.type = this.window.type;
                this.window.type = str3;
                SDLActivity.videoWindows.put(this.window.uri + this.window.type, this.window);
                this.window.setSmallBitmap();
                this.window.updateName();
                SDLActivity.mainWindow.setBigBitmap();
                SDLActivity.mainWindow.updateName();
            } catch (Exception e) {
                Log.e(SDLActivity.LOG_TAG, e.toString());
            }
        }
    }

    private void setFocusUserWindow(VideoWindow videoWindow) {
        if (parentActivity == null) {
            return;
        }
        try {
            setFocusUserHandler setfocususerhandler = new setFocusUserHandler();
            setfocususerhandler.window = videoWindow;
            parentActivity.runOnUiThread(setfocususerhandler);
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOrientation() {
        if (singleton != null && parentActivity != null) {
            Log.e(LOG_TAG, "updateOrientation" + currentOrientation);
            parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.14
                @Override // java.lang.Runnable
                public void run() {
                    Display defaultDisplay = ((WindowManager) SDLActivity.parentActivity.getSystemService("window")).getDefaultDisplay();
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    defaultDisplay.getRealMetrics(displayMetrics);
                    SDLActivity.screenWidth = displayMetrics.widthPixels;
                    SDLActivity.screenHeight = displayMetrics.heightPixels;
                    if (SDLActivity.toolbar != null) {
                        SDLActivity.layoutToolbar();
                    }
                    if (!SDLActivity.frontCamera || SDLActivity.currentOrientation == SDLActivity.ORIENTATION_UP || SDLActivity.currentOrientation == SDLActivity.ORIENTATION_DOWN) {
                        SDLActivity.rotation = Rotation.NORMAL;
                    } else if (SDLActivity.currentOrientation == SDLActivity.ORIENTATION_RIGHT || SDLActivity.currentOrientation == SDLActivity.ORIENTATION_LEFT) {
                        SDLActivity.rotation = Rotation.ROTATION_180;
                    }
                    VideoWindow userWindow = SDLActivity.this.getUserWindow(SDLActivity.selfURI, "video");
                    userWindow.updateRotation(SDLActivity.rotation);
                    if (SDLActivity.currentOrientation == SDLActivity.ORIENTATION_UP) {
                        SDLActivity.rotation = Rotation.NORMAL;
                    } else if (SDLActivity.currentOrientation == SDLActivity.ORIENTATION_RIGHT) {
                        SDLActivity.rotation = Rotation.ROTATION_90;
                    } else if (SDLActivity.currentOrientation == SDLActivity.ORIENTATION_LEFT) {
                        SDLActivity.rotation = Rotation.ROTATION_270;
                    } else if (SDLActivity.currentOrientation == SDLActivity.ORIENTATION_DOWN) {
                        SDLActivity.rotation = Rotation.ROTATION_180;
                    }
                    if (SDLActivity.mainWindow != userWindow) {
                        SDLActivity.mainWindow.updateRotation(SDLActivity.rotation);
                    }
                    for (VideoWindow videoWindow : SDLActivity.videoWindows.values()) {
                        if (videoWindow != userWindow) {
                            videoWindow.updateRotation(SDLActivity.rotation);
                        }
                    }
                    SDLActivity.showToolbar();
                }
            });
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) throws JSONException {
        JSONObject jSONObject;
        if (singleton == null && parentActivity != null) {
            Log.e(LOG_TAG, "onStart " + i);
            super.onStart(intent, i);
            ENABLE_TAKEPHOTO = jsonObject.optInt("takephoto", 0) == 1;
            selfURI = jsonObject.optString("fromuser", "LocalCamera" + System.currentTimeMillis());
            singleton = this;
            createMainLayout();
            createVideoLayout();
            createToolbar();
            createStatView();
            createNameView();
            createTimeView();
            createTimer();
            createSensorManager();
            createBroadcastReceiver();
            layoutToolbar();
            showToolbar();
            mScaleGestureDetector = new ScaleGestureDetector(this, new ScaleGestureListener());
            AudioManager audioManager = (AudioManager) parentActivity.getSystemService("audio");
            audioManager.setSpeakerphoneOn(speakerEnable);
            if (Build.BRAND.toUpperCase().contains("SAMSUNG")) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(2);
            }
            try {
                if (callEventListener != null && (jSONObject = jsonObject) != null) {
                    jSONObject.put("msgtype", "EventWindowOpened");
                    callEventListener.onMessage(jsonObject.toString());
                }
                if (connector == null) {
                    ConnectorPkg.initialize();
                    ConnectorPkg.setApplicationUIContext(parentActivity);
                }
                Connector connector2 = new Connector(null, Connector.ConnectorViewStyle.VIDYO_CONNECTORVIEWSTYLE_Default, 8, "*@VidyoClient info@VidyoConnector info warning", configLogFile(parentActivity), 0L);
                connector = connector2;
                connector2.registerLocalCameraEventListener(this);
                connector.registerLocalSpeakerEventListener(this);
                connector.registerLocalMicrophoneEventListener(this);
                connector.registerRemoteCameraEventListener(this);
                connector.registerParticipantEventListener(this);
                connector.registerLogEventListener(this, "info@VidyoClient info@VidyoConnector");
                connector.setAutoReconnect(true);
                connector.setAutoReconnectMaxAttempts(3);
                String strOptString = jsonObject.optString("portal", "");
                String strOptString2 = jsonObject.optString("chatroom", "");
                String strOptString3 = jsonObject.optString("fromuser", "");
                String strOptString4 = jsonObject.optString("pin", "");
                if (connector == null || strOptString2.length() <= 0) {
                    return;
                }
                is_vidyo_Connected = false;
                Log.e(LOG_TAG, String.format("JoinConference %s %s %s", strOptString, strOptString2, strOptString3));
                connector.connectToRoomAsGuest(strOptString, strOptString3, strOptString2, strOptString4, this);
            } catch (Exception e) {
                Log.e(LOG_TAG, e.toString());
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.e(LOG_TAG, "onDestroy");
        super.onDestroy();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        if (singleton == null) {
            return;
        }
        int i = currentOrientation;
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            fArr = mGData;
        } else if (type != 2) {
            return;
        } else {
            fArr = mMData;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = sensorEvent.values[i2];
        }
        if (Boolean.valueOf(SensorManager.getRotationMatrix(mR, mI, mGData, mMData)).booleanValue()) {
            SensorManager.getOrientation(mR, mOrientation);
            boolean z = getResources().getConfiguration().hardKeyboardHidden == 1;
            float[] fArr2 = mOrientation;
            float f = fArr2[1];
            float f2 = degreePerRadian;
            int i3 = (int) (f * f2);
            int i4 = (int) (fArr2[2] * f2);
            if (screenHeight < screenWidth) {
                if (i3 < -45) {
                    i = z ? ORIENTATION_UP : ORIENTATION_LEFT;
                } else if (i3 > 45) {
                    i = z ? ORIENTATION_DOWN : ORIENTATION_RIGHT;
                } else if (i4 < -45 && i4 > -135) {
                    i = z ? ORIENTATION_RIGHT : ORIENTATION_UP;
                } else if (i4 > 45 && i4 < 135) {
                    i = z ? ORIENTATION_LEFT : ORIENTATION_DOWN;
                }
            } else if (i3 < -45) {
                i = z ? ORIENTATION_LEFT : ORIENTATION_UP;
            } else if (i3 > 45) {
                i = z ? ORIENTATION_RIGHT : ORIENTATION_DOWN;
            } else if (i4 < -45 && i4 > -135) {
                i = z ? ORIENTATION_UP : ORIENTATION_RIGHT;
            } else if (i4 > 45 && i4 < 135) {
                i = z ? ORIENTATION_DOWN : ORIENTATION_LEFT;
            }
            if (i != currentOrientation) {
                currentOrientation = i;
                parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.15
                    @Override // java.lang.Runnable
                    public void run() {
                        SDLActivity.this.updateOrientation();
                    }
                });
            }
        }
    }

    private void onEventClicked(MotionEvent motionEvent) throws JSONException {
        if (mainLayoutParams.width == VIDEO_WINDOW_WIDTH) {
            zoomInWindow();
            return;
        }
        if (motionEvent.getRawY() > videoLayoutParams.y) {
            for (VideoWindow videoWindow : videoWindows.values()) {
                if (videoWindow.pointInView(motionEvent.getX() + videoLayout.getScrollX())) {
                    setFocusUserWindow(videoWindow);
                    return;
                }
            }
        }
        if (toolbar == null) {
            return;
        }
        switchToolbar();
        mainWindow.updateScale(0.0f);
        mainWindow.resizeWindow();
    }

    public class ScaleGestureListener implements ScaleGestureDetector.OnScaleGestureListener {
        private ScaleGestureListener() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            Log.i(SDLActivity.LOG_TAG, "onScale " + scaleGestureDetector.getFocusX() + " " + scaleGestureDetector.getFocusY());
            SDLActivity.singleTouchMoving = false;
            SDLActivity.mainWindow.updateScale(scaleGestureDetector.getScaleFactor());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            Log.e(SDLActivity.LOG_TAG, "onScaleBegin " + scaleGestureDetector.getFocusX() + " " + scaleGestureDetector.getFocusY());
            SDLActivity.mainWindow.updateFocus(scaleGestureDetector.getFocusX(), SDLActivity.screenHeight - scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            Log.e(SDLActivity.LOG_TAG, "onScaleEnd");
            SDLActivity.singleTouchMoving = false;
            if (SDLActivity.mainWindow.scale < 1.0f) {
                SDLActivity.mainWindow.updateScale(0.0f);
                SDLActivity.mainWindow.resizeWindow();
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        Log.e(LOG_TAG, motionEvent.toString());
        int action = motionEvent.getAction();
        if (action == 0) {
            textViewLogo.setVisibility(8);
            singleTouchMoving = motionEvent.getPointerCount() == 1;
            lastRawX = motionEvent.getRawX();
            lastRawY = motionEvent.getRawY();
            lastDownX = motionEvent.getX();
            lastDownY = motionEvent.getY();
        } else if (action == 2) {
            if (motionEvent.getPointerCount() > 2) {
                textViewLogo.setVisibility(0);
            }
            if (mainLayoutParams.width == VIDEO_WINDOW_WIDTH) {
                mainLayoutParams.x = (int) (r3.x + (motionEvent.getRawX() - lastRawX));
                mainLayoutParams.y = (int) (r3.y + (motionEvent.getRawY() - lastRawY));
                windowManager.updateViewLayout(mainLayout, mainLayoutParams);
                lastRawX = motionEvent.getRawX();
                lastRawY = motionEvent.getRawY();
                lastX = mainLayoutParams.x;
                lastY = mainLayoutParams.y;
            } else if (motionEvent.getPointerCount() == 1 && singleTouchMoving) {
                if (motionEvent.getRawY() > videoLayoutParams.y) {
                    videoLayout.scrollBy((int) (lastRawX - motionEvent.getRawX()), 0);
                    Iterator<VideoWindow> it2 = videoWindows.values().iterator();
                    while (it2.hasNext()) {
                        it2.next().imageView.updateLayout();
                    }
                } else {
                    mainWindow.updatePosition((int) (motionEvent.getRawX() - lastRawX), (int) (lastRawY - motionEvent.getRawY()));
                }
                lastRawX = motionEvent.getRawX();
                lastRawY = motionEvent.getRawY();
            }
        } else if (action == 1 && Math.abs(motionEvent.getX() - lastDownX) < 10.0f && Math.abs(motionEvent.getY() - lastDownY) < 10.0f) {
            onEventClicked(motionEvent);
        }
        return mScaleGestureDetector.onTouchEvent(motionEvent);
    }

    private static String configLogFile(Context context) {
        File file = new File(context.getCacheDir(), LOGS_FOLDER);
        deleteRecursive(file);
        File file2 = new File(file, LOG_FILE);
        file2.mkdirs();
        String[] list = file.list();
        if (list != null) {
            for (String str : list) {
                Log.e(LOG_TAG, "Cached log file: " + str);
            }
        }
        return file2.getAbsolutePath();
    }

    private static void deleteRecursive(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteRecursive(file2);
            }
        }
        file.delete();
    }

    public void callStartedCallback() throws JSONException {
        JSONObject jSONObject;
        Log.e(LOG_TAG, "callStartedCallback");
        try {
            timeBegin = System.currentTimeMillis() / 1000;
            if (callEventListener == null || (jSONObject = jsonObject) == null) {
                return;
            }
            jSONObject.put("msgtype", "EventConferenceStarted");
            callEventListener.onMessage(jsonObject.toString());
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public void callEndedCallback() throws JSONException {
        JSONObject jSONObject;
        Log.e(LOG_TAG, "callEndedCallback");
        try {
            if (callEventListener != null && (jSONObject = jsonObject) != null) {
                jSONObject.put("msgtype", "EventConferenceEnded");
                callEventListener.onMessage(jsonObject.toString());
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
        LeaveConference();
    }

    public static void FireEventError(String str) throws JSONException {
        JSONObject jSONObject;
        try {
            if (callEventListener == null || (jSONObject = jsonObject) == null) {
                return;
            }
            jSONObject.put("msgtype", "EventError");
            jsonObject.put(FirebaseAnalytics.Param.CONTENT, str);
            callEventListener.onMessage(jsonObject.toString());
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void StartActivity(Class<?> cls) throws PendingIntent.CanceledException {
        try {
            Activity activity = parentActivity;
            if (activity != null && cls == SDLActivity.class) {
                if (singleton == null && SIPActivity.singleton == null) {
                    Log.e(LOG_TAG, "StartService " + cls.getName());
                    parentActivity.startService(new Intent(parentActivity, (Class<?>) SDLActivity.class));
                    return;
                }
                return;
            }
            if (activity == null || cls != SIPActivity.class) {
                if (activity != null) {
                    Log.e(LOG_TAG, "StartActivity " + cls.getName());
                    Intent intent = new Intent();
                    intent.setClass(parentActivity, cls);
                    PendingIntent.getActivity(parentActivity, 0, intent, 0).send();
                    return;
                }
                return;
            }
            if (singleton == null && SIPActivity.singleton == null) {
                Log.e(LOG_TAG, "StartService " + cls.getName());
                parentActivity.startService(new Intent(parentActivity, (Class<?>) SIPActivity.class));
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void SendMsg2Agent(String str) {
        if (str == null) {
            return;
        }
        try {
            C0425qx c0425qx = webSocketClient;
            if (c0425qx != null && ((WebSocketState) c0425qx.mnz(247222, new Object[0])) == WebSocketState.OPEN) {
                Log.e(LOG_TAG, "SendMsg2Agent " + str);
            } else {
                msgWillBeSent = str;
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void ReleaseCall() throws JSONException {
        JSONObject jSONObject;
        try {
            Log.e(LOG_TAG, "ReleaseCall");
            JSONObject jSONObject2 = jsonObject;
            if (jSONObject2 != null) {
                jSONObject2.put("msgtype", "ReleaseCall");
                SendMsg2Agent(jsonObject.toString());
            }
            if (callEventListener != null && (jSONObject = jsonObject) != null) {
                jSONObject.put("msgtype", "EventWindowClosed");
                callEventListener.onMessage(jsonObject.toString());
            }
            msgWillBeSent = null;
            new Thread(new Runnable() { // from class: org.libsdl.app.SDLActivity.16
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    try {
                        if (SDLActivity.connector != null) {
                            SDLActivity.connector.unregisterLocalCameraEventListener();
                            SDLActivity.connector.unregisterLocalSpeakerEventListener();
                            SDLActivity.connector.unregisterLocalMicrophoneEventListener();
                            SDLActivity.connector.unregisterRemoteCameraEventListener();
                            SDLActivity.connector = null;
                        }
                        if (SDLActivity.callEventListener == null || SDLActivity.jsonObject == null) {
                            return;
                        }
                        SDLActivity.jsonObject.put("msgtype", "EventConferenceEnded");
                        SDLActivity.callEventListener.onMessage(SDLActivity.jsonObject.toString());
                    } catch (Exception e) {
                        Log.e(SDLActivity.LOG_TAG, e.toString());
                    }
                }
            }).start();
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void updateMainTile(String str) {
        TextView textView;
        if (singleton == null || (textView = textViewName) == null) {
            return;
        }
        textView.setText(str);
    }

    public static void updateAudioDevice() {
        if (singleton == null) {
            return;
        }
        layoutToolbar();
        if (speakerEnable) {
            btnSpeaker.setBackgroundResource(R.drawable.speaker_1);
            ((AudioManager) parentActivity.getSystemService("audio")).setSpeakerphoneOn(true);
        } else {
            btnSpeaker.setBackgroundResource(R.drawable.speaker_0);
            ((AudioManager) parentActivity.getSystemService("audio")).setSpeakerphoneOn(false);
        }
    }

    public static void setSpeakerOn(boolean z) {
        Activity activity = parentActivity;
        if (activity == null) {
            return;
        }
        speakerEnable = z;
        activity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.17
            @Override // java.lang.Runnable
            public void run() {
                SDLActivity.updateAudioDevice();
            }
        });
    }

    public static void zoomInWindow() throws JSONException {
        JSONObject jSONObject;
        if (singleton == null) {
            return;
        }
        Log.e(LOG_TAG, "zoomInWindow");
        showToolbar();
        windowManager.removeViewImmediate(videoLayout);
        windowManager.addView(videoLayout, videoLayoutParams);
        if (videoWindows.values().size() > 0) {
            videoLayout.setVisibility(0);
        } else {
            videoLayout.setVisibility(8);
        }
        mainLayoutParams.x = 0;
        mainLayoutParams.y = 0;
        mainLayoutParams.width = screenWidth;
        mainLayoutParams.height = screenHeight;
        windowManager.updateViewLayout(mainLayout, mainLayoutParams);
        mainWindow.updateLayout(new AbsoluteLayout.LayoutParams(mainLayoutParams.width, mainLayoutParams.height, 0, 0));
        mainWindow.setBigBitmap();
        try {
            if (callEventListener == null || (jSONObject = jsonObject) == null) {
                return;
            }
            jSONObject.put("msgtype", "EventWindowMaximized");
            callEventListener.onMessage(jsonObject.toString());
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void zoomOutWindow() throws JSONException {
        AbsoluteLayout absoluteLayout;
        JSONObject jSONObject;
        if (singleton == null || (absoluteLayout = mainLayout) == null || absoluteLayout.getParent() == null || mainLayoutParams.width == VIDEO_WINDOW_WIDTH) {
            return;
        }
        hideToolbar();
        Log.e(LOG_TAG, "zoomOutWindow");
        videoLayout.setVisibility(8);
        mainWindow.textView.setVisibility(8);
        btnZoomOut.setVisibility(8);
        btnSignal.setVisibility(8);
        textViewStat.setVisibility(8);
        textViewTime.setVisibility(8);
        textViewName.setVisibility(8);
        toolbar.setVisibility(8);
        toolbar2.setVisibility(8);
        mainLayoutParams.x = (int) lastX;
        mainLayoutParams.y = (int) lastY;
        mainLayoutParams.width = VIDEO_WINDOW_WIDTH;
        mainLayoutParams.height = VIDEO_WINDOW_WIDTH;
        windowManager.updateViewLayout(mainLayout, mainLayoutParams);
        mainWindow.updateLayout(new AbsoluteLayout.LayoutParams(mainLayoutParams.width, mainLayoutParams.height, 0, 0));
        mainWindow.setSmallBitmap();
        try {
            if (callEventListener != null && (jSONObject = jsonObject) != null) {
                jSONObject.put("msgtype", "EventWindowMinimized");
                callEventListener.onMessage(jsonObject.toString());
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void zoomMiniWindow() throws JSONException {
        JSONObject jSONObject;
        if (singleton == null) {
            return;
        }
        Log.e(LOG_TAG, "zoomMiniWindow");
        videoLayout.setVisibility(8);
        mainWindow.textView.setVisibility(8);
        btnZoomOut.setVisibility(8);
        btnSignal.setVisibility(8);
        textViewStat.setVisibility(8);
        textViewTime.setVisibility(8);
        textViewName.setVisibility(8);
        toolbar.setVisibility(8);
        toolbar2.setVisibility(8);
        mainLayoutParams.x = (int) lastX;
        mainLayoutParams.y = (int) lastY;
        mainLayoutParams.width = 0;
        mainLayoutParams.height = 0;
        windowManager.updateViewLayout(mainLayout, mainLayoutParams);
        mainWindow.updateLayout(new AbsoluteLayout.LayoutParams(mainLayoutParams.width, mainLayoutParams.height, 0, 0));
        mainWindow.setSmallBitmap();
        try {
            if (callEventListener == null || (jSONObject = jsonObject) == null) {
                return;
            }
            jSONObject.put("msgtype", "EventWindowDisapear");
            callEventListener.onMessage(jsonObject.toString());
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void showWindow() {
        if (parentActivity == null) {
            return;
        }
        Log.e(LOG_TAG, "showWindow");
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.18
            @Override // java.lang.Runnable
            public void run() {
                if (SDLActivity.mainLayout != null && SDLActivity.mainLayout.getParent() == null) {
                    SDLActivity.windowManager.addView(SDLActivity.mainLayout, SDLActivity.mainLayoutParams);
                }
                if (SDLActivity.videoLayout == null || SDLActivity.videoLayout.getParent() != null) {
                    return;
                }
                SDLActivity.windowManager.addView(SDLActivity.videoLayout, SDLActivity.videoLayoutParams);
            }
        });
    }

    public static void hideWindow() {
        if (parentActivity == null) {
            return;
        }
        Log.e(LOG_TAG, "hideWindow");
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.19
            @Override // java.lang.Runnable
            public void run() {
                if (SDLActivity.mainLayout != null && SDLActivity.mainLayout.getParent() != null) {
                    SDLActivity.windowManager.removeViewImmediate(SDLActivity.mainLayout);
                }
                if (SDLActivity.videoLayout == null || SDLActivity.videoLayout.getParent() == null) {
                    return;
                }
                SDLActivity.windowManager.removeViewImmediate(SDLActivity.videoLayout);
            }
        });
    }

    public static void closeWindow() {
        if (parentActivity == null) {
            return;
        }
        Log.e(LOG_TAG, "closeWindow");
        parentActivity.runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.20
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (SDLActivity.singleton == null) {
                    return;
                }
                SDLActivity.sensorManager.unregisterListener(SDLActivity.singleton);
                SDLActivity.sensorManager.unregisterListener(SDLActivity.singleton, SDLActivity.accSensor);
                SDLActivity.sensorManager.unregisterListener(SDLActivity.singleton, SDLActivity.magSensor);
                SDLActivity.sensorManager.unregisterListener(SDLActivity.singleton, SDLActivity.disSensor);
                SDLActivity.timerTime.cancel();
                SDLActivity.timerCPU.cancel();
                SDLActivity.timerTime = null;
                SDLActivity.timerCPU = null;
                try {
                    SDLActivity.parentActivity.unregisterReceiver(SDLActivity.mBroadcastReceiver);
                    SDLActivity.mBroadcastReceiver = null;
                } catch (Exception e) {
                    Log.e(SDLActivity.LOG_TAG, e.toString());
                }
                SDLActivity.sensorManager = null;
                SDLActivity.accSensor = null;
                SDLActivity.magSensor = null;
                SDLActivity.disSensor = null;
                if (SDLActivity.videoLayout != null && SDLActivity.videoLayout.getParent() != null) {
                    SDLActivity.windowManager.removeViewImmediate(SDLActivity.videoLayout);
                }
                if (SDLActivity.mainLayout != null && SDLActivity.mainLayout.getParent() != null) {
                    SDLActivity.windowManager.removeViewImmediate(SDLActivity.mainLayout);
                }
                SDLActivity.windowManager = null;
                SDLActivity.videoLayout = null;
                SDLActivity.mainLayout = null;
                Iterator it2 = SDLActivity.videoWindows.values().iterator();
                while (it2.hasNext()) {
                    ((VideoWindow) it2.next()).closeWindow();
                }
                SDLActivity.videoWindows.clear();
                SDLActivity.nameURIs.clear();
                SDLActivity.bmpAvatar.recycle();
                SDLActivity.bmpBackground0.recycle();
                SDLActivity.bmpBackground1.recycle();
                SDLActivity.bmpAvatar = null;
                SDLActivity.bmpBackground0 = null;
                SDLActivity.bmpBackground1 = null;
                SDLActivity.btnSpeaker = null;
                SDLActivity.btnMuteMicphone = null;
                SDLActivity.btnMuteCamera = null;
                SDLActivity.btnSwitchCamera = null;
                SDLActivity.btnBeautify = null;
                SDLActivity.btnTakePhoto = null;
                SDLActivity.btnZoomOut = null;
                SDLActivity.btnHangup = null;
                SDLActivity.toolbar = null;
                SDLActivity.ReleaseCall();
                SDLActivity.singleton.stopSelf();
                SDLActivity.singleton = null;
            }
        });
    }

    public static void OnOrientationChanged() {
        try {
            Display defaultDisplay = ((WindowManager) parentActivity.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            screenWidth = displayMetrics.widthPixels;
            screenHeight = displayMetrics.heightPixels;
            if (mainLayoutParams.width > VIDEO_WINDOW_WIDTH) {
                zoomInWindow();
            } else {
                zoomOutWindow();
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void onTouchEvent(MotionEvent motionEvent) throws JSONException {
        AbsoluteLayout absoluteLayout;
        SDLActivity sDLActivity = singleton;
        if (sDLActivity == null || (absoluteLayout = mainLayout) == null) {
            return;
        }
        sDLActivity.onTouch(absoluteLayout, motionEvent);
    }

    public static String formatTime(long j) {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        long j2 = jCurrentTimeMillis % 60;
        long j3 = jCurrentTimeMillis / 60;
        long j4 = j3 % 60;
        long j5 = j3 / 60;
        if (is_vidyo_Connected) {
            return String.format("%02d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j2));
        }
        return String.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j2));
    }

    public static boolean checkOp(int i) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) parentActivity.getSystemService("appops");
            return ((Integer) appOpsManager.getClass().getDeclaredMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(Binder.getCallingUid()), parentActivity.getPackageName())).intValue() == 0;
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return false;
        }
    }

    public static String getCpuUsage() throws InterruptedException {
        try {
            long totalCpuTime = getTotalCpuTime();
            long appCpuTime = getAppCpuTime();
            Thread.sleep(300L);
            return String.format("%.0f", Float.valueOf(Math.abs(((getAppCpuTime() - appCpuTime) * 100.0f) / (getTotalCpuTime() - totalCpuTime))));
        } catch (Exception unused) {
            return "0";
        }
    }

    public static long getTotalCpuTime() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            return Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
            return 0L;
        }
    }

    public static long getAppCpuTime() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/stat")), 1000);
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            return Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static Bitmap makeRoundCorner(Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = height / 2;
        if (width > height) {
            i4 = (width - height) / 2;
            i3 = i4 + height;
            i2 = height;
            i = 0;
        } else {
            i = (height - width) / 2;
            i2 = i + width;
            f = width / 2;
            i3 = width;
            i4 = 0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(i4, i, i3, i2);
        RectF rectF = new RectF(rect);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static void copyIfNotExist(int i, String str) {
        try {
            if (parentActivity == null || new File(str).exists()) {
                return;
            }
            Log.e(LOG_TAG, str);
            copyFromPackage(i, str);
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void copyFromPackage(int i, String str) throws Resources.NotFoundException, IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            InputStream inputStreamOpenRawResource = parentActivity.getResources().openRawResource(i);
            byte[] bArr = new byte[8048];
            while (true) {
                int i2 = inputStreamOpenRawResource.read(bArr);
                if (i2 != -1) {
                    fileOutputStream.write(bArr, 0, i2);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStreamOpenRawResource.close();
                    return;
                }
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void addCallEventListener(CallEventListener callEventListener2) {
        Log.e(LOG_TAG, "addCallEventListener");
        callEventListener = callEventListener2;
    }

    public static String TakePhoto() {
        Log.e(LOG_TAG, "TakePhoto");
        if (mainWindow.uri.equals(selfURI) && mainWindow.bitmap != null && !mainWindow.bitmap.isRecycled()) {
            return bitmap2Base64(mainWindow.bitmap);
        }
        for (VideoWindow videoWindow : videoWindows.values()) {
            if (!videoWindow.uri.equals(selfURI) && videoWindow.bitmap != null && !videoWindow.bitmap.isRecycled()) {
                return bitmap2Base64(videoWindow.bitmap);
            }
        }
        return "data:image/jpeg;base64,";
    }

    private static String bitmap2Base64(Bitmap bitmap) throws Throwable {
        String str = "data:image/jpeg;base64,";
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream2);
                        str = "data:image/jpeg;base64," + Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                        byteArrayOutputStream2.flush();
                        byteArrayOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        Log.e(LOG_TAG, e.toString());
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.flush();
                            byteArrayOutputStream.close();
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.flush();
                                byteArrayOutputStream.close();
                            } catch (Exception e2) {
                                Log.e(LOG_TAG, e2.toString());
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            Log.e(LOG_TAG, e4.toString());
        }
        return str;
    }

    public static void LeaveConference() {
        try {
            Log.e(LOG_TAG, "LeaveConference");
            is_vidyo_Connected = false;
            if (singleton != null) {
                closeWindow();
            }
            if (SIPActivity.singleton != null) {
                SIPActivity.closeWindow();
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void UploadLogs() {
        try {
            Log.e(LOG_TAG, "UploadLogs");
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void JoinConference(String str) {
        try {
            String strOptString = new JSONObject(str).optString("calltype");
            if (!"vidyo".equals(strOptString) || SIPActivity.singleton == null) {
                if (!"sip".equals(strOptString) || singleton == null) {
                    Log.e(LOG_TAG, "JoinConference " + str);
                    JSONObject jSONObject = new JSONObject(str);
                    jsonObject = jSONObject;
                    String strOptString2 = jSONObject.optString("calltype");
                    String strOptString3 = jsonObject.optString("portal");
                    String strOptString4 = jsonObject.optString("fromuser");
                    String strOptString5 = jsonObject.optString("chatroom");
                    String strOptString6 = jsonObject.optString("pin");
                    String strOptString7 = jsonObject.optString("sbc");
                    String strOptString8 = jsonObject.optString("routepoint");
                    if (!"vidyo".equals(strOptString2)) {
                        if ("sip".equals(strOptString2)) {
                            Log.e(LOG_TAG, strOptString7);
                            Log.e(LOG_TAG, strOptString4);
                            Log.e(LOG_TAG, strOptString8);
                            if (strOptString7.length() <= 0 || strOptString4.length() <= 0 || strOptString8.length() <= 0) {
                                return;
                            }
                            if (SIPActivity.singleton == null) {
                                SIPActivity.SetParent(parentActivity);
                                StartActivity(SIPActivity.class);
                            }
                            SIPActivity.SIPClientEnableLog(0);
                            SIPActivity.SIPClientMakeCall(strOptString7, strOptString4, strOptString8, str);
                            return;
                        }
                        return;
                    }
                    Log.e(LOG_TAG, strOptString3);
                    Log.e(LOG_TAG, strOptString4);
                    Log.e(LOG_TAG, strOptString5);
                    VidyoMobileSetPortal(strOptString3);
                    if (strOptString5.length() <= 0 || strOptString4.length() <= 0) {
                        return;
                    }
                    if (singleton == null) {
                        StartActivity(SDLActivity.class);
                    } else if (connector != null) {
                        is_vidyo_Connected = false;
                        Log.e(LOG_TAG, String.format("JoinConference %s %s %s", strOptString3, strOptString5, strOptString4));
                        connector.connectToRoomAsGuest(strOptString3, strOptString4, strOptString5, strOptString6, singleton);
                    }
                }
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void SendMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("calltype");
            String strOptString2 = jSONObject.optString("msgtype");
            if (!"vidyo".equals(strOptString) || SIPActivity.singleton == null) {
                if (!"sip".equals(strOptString) || singleton == null) {
                    if ("RouteRequest".equals(strOptString2)) {
                        if ("vidyo".equals(strOptString) && singleton == null) {
                            StartActivity(SDLActivity.class);
                            jsonObject = new JSONObject(str);
                            SendMsg2Agent(str);
                            return;
                        } else {
                            if ("sip".equals(strOptString) && SIPActivity.singleton == null) {
                                SIPActivity.SetParent(parentActivity);
                                StartActivity(SIPActivity.class);
                                jsonObject = new JSONObject(str);
                                SendMsg2Agent(str);
                                return;
                            }
                            return;
                        }
                    }
                    jsonObject = new JSONObject(str);
                    SendMsg2Agent(str);
                }
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void RequestPermissions(Activity activity, String str) {
        try {
            Log.e(LOG_TAG, "RequestPermissions " + str);
            PermissionActivity.RequestPermissions(activity, str);
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }

    public static void initXChatKit(Activity activity, String str) {
        try {
            if (singleton == null && SIPActivity.singleton == null) {
                Log.e(LOG_TAG, "initXChatKit " + str);
                JSONObject jSONObject = new JSONObject(str);
                jsonObject = jSONObject;
                parentActivity = activity;
                String strOptString = jSONObject.optString("msgtype");
                if (webSocketStarted) {
                    return;
                }
                String str2 = activity.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) + "/ringback.wav";
                copyIfNotExist(R.raw.ringback, str2);
                SIPActivity.SIPClientStart(parentActivity, str2, activity.getFilesDir().getPath());
                if ("RouteRequest".equals(strOptString)) {
                    webSocketStarted = true;
                    new WebSocketThread().start();
                }
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, e.toString());
        }
    }
}
