package com.changingtec.signaturepad;

import a.b;
import a.c;
import a.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.gson.Gson;
import com.nimbusds.jose.jwk.JWKParameterNames;
import com.silkimen.http.HttpRequest;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class SignaturePad extends ConstraintLayout {
    public static final Object y = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final List<d> f11a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final RectF f;
    public final List<d> g;
    public final b h;
    public final a.a i;
    public int j;
    public int k;
    public final float l;
    public boolean m;
    public String n;
    public String o;
    public final Paint p;
    public Bitmap q;
    public Canvas r;
    public final List<c> s;
    public long t;
    public int u;
    public int v;
    public a w;
    public final Gson x;

    public interface a {
        void a();
    }

    public SignaturePad(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new a.a();
        this.m = false;
        this.n = "";
        this.o = "";
        Paint paint = new Paint();
        this.p = paint;
        this.q = null;
        this.r = null;
        this.t = 0L;
        this.x = new Gson();
        ConstraintLayout.inflate(getContext(), R.layout.signature_pad, this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SignaturePad, 0, 0);
        try {
            this.v = 2;
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SignaturePad_penMinWidth, a(2));
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SignaturePad_penMaxWidth, a(2));
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.SignaturePad_penColorPad, ViewCompat.MEASURED_STATE_MASK);
            this.u = color;
            paint.setColor(color);
            this.l = typedArrayObtainStyledAttributes.getFloat(R.styleable.SignaturePad_velocityFilterWeight, 0.9f);
            typedArrayObtainStyledAttributes.recycle();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            this.f = new RectF();
            this.f11a = new ArrayList();
            this.s = new ArrayList();
            this.g = new ArrayList();
            this.h = new b();
            setBackgroundColor(-1);
            clearSign();
            b();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        clearSign();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(View view) {
        synchronized (y) {
            this.m = false;
        }
        this.t = 0L;
        a aVar = this.w;
        if (aVar != null) {
            aVar.a();
        }
    }

    private Bitmap getTransparentSignatureBitmap() {
        a();
        return this.q;
    }

    private void setPenColor(int i) {
        this.u = i;
        this.p.setColor(i);
    }

    public final int a(int i) {
        return Math.round(getContext().getResources().getDisplayMetrics().density * i);
    }

    public final b a(d dVar, d dVar2, d dVar3) {
        float f = dVar.f9a;
        float f2 = dVar2.f9a;
        float f3 = f - f2;
        float f4 = dVar.b;
        float f5 = dVar2.b;
        float f6 = f4 - f5;
        float f7 = dVar3.f9a;
        float f8 = f2 - f7;
        float f9 = dVar3.b;
        float f10 = f5 - f9;
        float f11 = (f + f2) / 2.0f;
        float f12 = (f4 + f5) / 2.0f;
        float f13 = (f2 + f7) / 2.0f;
        float f14 = (f5 + f9) / 2.0f;
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f6 * f6));
        float fSqrt2 = (float) Math.sqrt((f8 * f8) + (f10 * f10));
        float f15 = f11 - f13;
        float f16 = f12 - f14;
        float f17 = fSqrt2 / (fSqrt + fSqrt2);
        if (Float.isNaN(f17)) {
            f17 = 0.0f;
        }
        float f18 = (f16 * f17) + f14;
        float f19 = dVar2.f9a - ((f15 * f17) + f13);
        float f20 = dVar2.b - f18;
        b bVar = this.h;
        d dVarA = a(f11 + f19, f12 + f20);
        d dVarA2 = a(f13 + f19, f14 + f20);
        bVar.f7a = dVarA;
        bVar.b = dVarA2;
        return bVar;
    }

    public final d a(float f, float f2) {
        int size = this.g.size();
        d dVar = size == 0 ? new d() : this.g.remove(size - 1);
        dVar.f9a = f;
        dVar.b = f2;
        dVar.c = System.currentTimeMillis();
        return dVar;
    }

    public final void a() {
        if (this.q != null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.q = bitmapCreateBitmap;
        bitmapCreateBitmap.eraseColor(0);
        this.r = new Canvas(this.q);
    }

    public final void a(d dVar) {
        this.f11a.add(dVar);
        int size = this.f11a.size();
        int i = 0;
        if (size <= 3) {
            if (size == 1) {
                d dVar2 = this.f11a.get(0);
                this.f11a.add(a(dVar2.f9a, dVar2.b));
                return;
            }
            return;
        }
        b bVarA = a(this.f11a.get(0), this.f11a.get(1), this.f11a.get(2));
        d dVar3 = bVarA.b;
        this.g.add(bVarA.f7a);
        b bVarA2 = a(this.f11a.get(1), this.f11a.get(2), this.f11a.get(3));
        d dVar4 = bVarA2.f7a;
        this.g.add(bVarA2.b);
        a.a aVar = this.i;
        d dVar5 = this.f11a.get(1);
        d dVar6 = this.f11a.get(2);
        aVar.f6a = dVar5;
        aVar.b = dVar3;
        aVar.c = dVar4;
        aVar.d = dVar6;
        long j = dVar6.c - dVar5.c;
        if (j <= 0) {
            j = 1;
        }
        float fSqrt = ((float) Math.sqrt(Math.pow(dVar5.f9a - dVar6.f9a, 2.0d) + Math.pow(dVar5.b - dVar6.b, 2.0d))) / j;
        if (Float.isInfinite(fSqrt) || Float.isNaN(fSqrt)) {
            fSqrt = 0.0f;
        }
        if (Float.isNaN(fSqrt)) {
            fSqrt = 0.0f;
        }
        float f = this.l;
        float f2 = (fSqrt * f) + ((1.0f - f) * this.d);
        float fMax = Math.max(this.k / (f2 + 1.0f), this.j);
        float f3 = this.e;
        a();
        float strokeWidth = this.p.getStrokeWidth();
        float f4 = fMax - f3;
        double d = 0.0d;
        double d2 = 0.0d;
        float fSqrt2 = 0.0f;
        while (i <= 10) {
            float f5 = i / 10;
            double dA = aVar.a(f5, aVar.f6a.f9a, aVar.b.f9a, aVar.c.f9a, aVar.d.f9a);
            double dA2 = aVar.a(f5, aVar.f6a.b, aVar.b.b, aVar.c.b, aVar.d.b);
            if (i > 0) {
                double d3 = dA - d2;
                double d4 = dA2 - d;
                d = dA2;
                fSqrt2 = (float) (fSqrt2 + Math.sqrt((d3 * d3) + (d4 * d4)));
            } else {
                d = dA2;
            }
            i++;
            d2 = dA;
        }
        float fFloor = (float) Math.floor(fSqrt2);
        if (fFloor != 0.0f) {
            int i2 = 0;
            while (true) {
                float f6 = i2;
                if (f6 >= fFloor) {
                    break;
                }
                float f7 = f6 / fFloor;
                float f8 = f7 * f7;
                float f9 = f8 * f7;
                float f10 = 1.0f - f7;
                float f11 = f10 * f10;
                float f12 = f11 * f10;
                d dVar7 = aVar.f6a;
                float f13 = dVar7.f9a * f12;
                float f14 = f11 * 3.0f * f7;
                d dVar8 = aVar.b;
                float f15 = f13 + (dVar8.f9a * f14);
                float f16 = f10 * 3.0f * f8;
                d dVar9 = aVar.c;
                float f17 = f15 + (dVar9.f9a * f16);
                d dVar10 = aVar.d;
                float f18 = f17 + (dVar10.f9a * f9);
                float f19 = (f12 * dVar7.b) + (f14 * dVar8.b) + (f16 * dVar9.b) + (dVar10.b * f9);
                this.p.setStrokeWidth((f9 * f4) + f3);
                this.r.drawPoint(f18, f19, this.p);
                RectF rectF = this.f;
                if (f18 < rectF.left) {
                    rectF.left = f18;
                } else if (f18 > rectF.right) {
                    rectF.right = f18;
                }
                if (f19 < rectF.top) {
                    rectF.top = f19;
                } else if (f19 > rectF.bottom) {
                    rectF.bottom = f19;
                }
                i2++;
            }
        } else {
            d dVar11 = aVar.f6a;
            float f20 = dVar11.f9a * 0.0f;
            d dVar12 = aVar.b;
            float f21 = f20 + (dVar12.f9a * 0.0f);
            d dVar13 = aVar.c;
            float f22 = f21 + (dVar13.f9a * 0.0f);
            d dVar14 = aVar.d;
            float f23 = f22 + (dVar14.f9a * 1.0f);
            float f24 = (dVar11.b * 0.0f) + (dVar12.b * 0.0f) + (dVar13.b * 0.0f) + (dVar14.b * 1.0f);
            this.p.setStrokeWidth(f3 + (f4 * 1.0f));
            this.r.drawPoint(f23, f24, this.p);
        }
        this.p.setStrokeWidth(strokeWidth);
        this.d = f2;
        this.e = fMax;
        this.g.add(this.f11a.remove(0));
        this.g.add(dVar3);
        this.g.add(dVar4);
    }

    public final void b() {
        ((AppCompatButton) findViewById(R.id.clear_sign_button)).setOnClickListener(new View.OnClickListener() { // from class: com.changingtec.signaturepad.SignaturePad$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
        ((AppCompatButton) findViewById(R.id.finish_sign_button)).setOnClickListener(new View.OnClickListener() { // from class: com.changingtec.signaturepad.SignaturePad$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(view);
            }
        });
    }

    public final void b(float f, float f2) {
        this.f.left = Math.min(this.b, f);
        this.f.right = Math.max(this.b, f);
        this.f.top = Math.min(this.c, f2);
        this.f.bottom = Math.max(this.c, f2);
    }

    public final boolean c() {
        boolean z;
        synchronized (y) {
            z = this.m;
        }
        return z;
    }

    public void clearSign() {
        List<d> list = this.f11a;
        if (list != null) {
            list.clear();
        }
        this.s.clear();
        this.d = 0.0f;
        this.e = (this.j + this.k) / 2.0f;
        if (this.q != null) {
            this.q = null;
            a();
        }
        invalidate();
    }

    public Bitmap getSignatureImage() {
        Bitmap transparentSignatureBitmap = getTransparentSignatureBitmap();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(transparentSignatureBitmap.getWidth(), transparentSignatureBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (c()) {
            Log.w("SignaturePad", "簽名尚未結束就進行取簽名影像動作");
        } else {
            new Canvas(bitmapCreateBitmap).drawBitmap(transparentSignatureBitmap, 0.0f, 0.0f, (Paint) null);
        }
        return bitmapCreateBitmap;
    }

    public String getSignatureTrajectory() throws IllegalStateException, IOException, IllegalArgumentException {
        String message;
        Result result = new Result();
        if (c()) {
            result.code = 25013;
            message = "簽名尚未結束就進行取軌跡動作";
        } else {
            if (this.s.size() != 0) {
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                StringWriter stringWriter = new StringWriter();
                try {
                    xmlSerializerNewSerializer.setOutput(stringWriter);
                    xmlSerializerNewSerializer.startDocument(HttpRequest.CHARSET_UTF8, Boolean.TRUE);
                    String str = null;
                    xmlSerializerNewSerializer.startTag(null, "Signature");
                    xmlSerializerNewSerializer.startTag(null, "StartTime");
                    xmlSerializerNewSerializer.text(this.n);
                    xmlSerializerNewSerializer.endTag(null, "StartTime");
                    xmlSerializerNewSerializer.startTag(null, "FinishTime");
                    xmlSerializerNewSerializer.text(this.o);
                    xmlSerializerNewSerializer.endTag(null, "FinishTime");
                    for (c cVar : this.s) {
                        xmlSerializerNewSerializer.startTag(str, "Data");
                        xmlSerializerNewSerializer.startTag(str, "x");
                        xmlSerializerNewSerializer.text("" + ((int) cVar.f8a.x));
                        xmlSerializerNewSerializer.endTag(null, "x");
                        xmlSerializerNewSerializer.startTag(null, JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE);
                        xmlSerializerNewSerializer.text("" + ((int) cVar.f8a.y));
                        xmlSerializerNewSerializer.endTag(null, JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE);
                        xmlSerializerNewSerializer.startTag(null, "time");
                        xmlSerializerNewSerializer.text("" + cVar.b);
                        xmlSerializerNewSerializer.endTag(null, "time");
                        xmlSerializerNewSerializer.startTag(null, "touch");
                        xmlSerializerNewSerializer.text(cVar.c + "");
                        xmlSerializerNewSerializer.endTag(null, "touch");
                        xmlSerializerNewSerializer.startTag(null, "width");
                        xmlSerializerNewSerializer.text(cVar.d + "");
                        xmlSerializerNewSerializer.endTag(null, "width");
                        xmlSerializerNewSerializer.startTag(null, "color");
                        xmlSerializerNewSerializer.text(Integer.toHexString(cVar.e));
                        xmlSerializerNewSerializer.endTag(null, "color");
                        xmlSerializerNewSerializer.endTag(null, "Data");
                        str = null;
                    }
                    xmlSerializerNewSerializer.endTag(str, "Signature");
                    xmlSerializerNewSerializer.endDocument();
                    xmlSerializerNewSerializer.flush();
                    result.code = 0;
                    result.data = stringWriter.toString();
                } catch (IOException e) {
                    result.code = 25054;
                    message = e.getMessage();
                }
                return this.x.toJson(result);
            }
            result.code = 25052;
            message = "簽名軌跡為空";
        }
        result.message = message;
        return this.x.toJson(result);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap = this.q;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.p);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        clearSign();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar;
        if (!isEnabled() || !c()) {
            return false;
        }
        float x = motionEvent.getX();
        float y2 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.t == 0) {
                this.t = System.currentTimeMillis();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            this.f11a.clear();
            this.b = x;
            this.c = y2;
            a(a(x, y2));
            cVar = new c();
            PointF pointF = new PointF();
            cVar.f8a = pointF;
            pointF.x = x;
            pointF.y = y2;
            cVar.c = 0;
            cVar.d = this.v;
            cVar.e = this.u;
        } else {
            if (action == 1) {
                b(x, y2);
                a(a(x, y2));
                c cVar2 = new c();
                PointF pointF2 = new PointF();
                cVar2.f8a = pointF2;
                pointF2.x = x;
                pointF2.y = y2;
                cVar2.c = 2;
                cVar2.e = this.u;
                cVar2.d = this.v;
                cVar2.b = System.currentTimeMillis() - this.t;
                this.s.add(cVar2);
                if (this.f11a.size() == 3) {
                    a(a(x, y2));
                    cVar2.b = System.currentTimeMillis() - this.t;
                    this.s.add(cVar2);
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                RectF rectF = this.f;
                float f = rectF.left;
                float f2 = this.k;
                invalidate((int) (f - f2), (int) (rectF.top - f2), (int) (rectF.right + f2), (int) (rectF.bottom + f2));
                return true;
            }
            if (action != 2) {
                return false;
            }
            b(x, y2);
            a(a(x, y2));
            cVar = new c();
            PointF pointF3 = new PointF();
            cVar.f8a = pointF3;
            pointF3.x = x;
            pointF3.y = y2;
            cVar.c = 1;
            cVar.e = this.u;
            cVar.d = this.v;
        }
        cVar.b = System.currentTimeMillis() - this.t;
        this.s.add(cVar);
        RectF rectF2 = this.f;
        float f3 = rectF2.left;
        float f22 = this.k;
        invalidate((int) (f3 - f22), (int) (rectF2.top - f22), (int) (rectF2.right + f22), (int) (rectF2.bottom + f22));
        return true;
    }

    public void setFinishButtonText(String str) {
        ((Button) findViewById(R.id.finish_sign_button)).setText(str);
    }

    public void setFinishTimeStamp(String str) {
        this.o = str;
    }

    public void setPenColor(String str) {
        try {
            setPenColor(Color.parseColor(str));
        } catch (IllegalArgumentException unused) {
            setPenColor(Color.parseColor("#000000"));
        }
    }

    public void setPenWidth(int i) {
        this.v = i;
        this.j = a(i);
        this.k = a(i);
    }

    public String startSign(String str, a aVar) {
        Result result = new Result();
        if (c()) {
            result.code = 25014;
            result.message = "已開始簽章，重複執行";
            return this.x.toJson(result);
        }
        clearSign();
        synchronized (y) {
            this.m = true;
        }
        this.n = str;
        this.w = aVar;
        result.code = 0;
        result.data = "";
        return this.x.toJson(result);
    }
}
