package com.vidyo.GPUImage;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class GPUImageEmbossFilter extends GPUImage3x3ConvolutionFilter {
    private float mIntensity;

    public GPUImageEmbossFilter() {
        this(1.0f);
    }

    public GPUImageEmbossFilter(float f) {
        this.mIntensity = f;
    }

    @Override // com.vidyo.GPUImage.GPUImage3x3ConvolutionFilter, com.vidyo.GPUImage.GPUImage3x3TextureSamplingFilter, com.vidyo.GPUImage.GPUImageFilter
    public void onInit() {
        super.onInit();
        setIntensity(this.mIntensity);
    }

    public void setIntensity(float f) {
        this.mIntensity = f;
        float f2 = -f;
        setConvolutionKernel(new float[]{(-2.0f) * f, f2, 0.0f, f2, 1.0f, f, 0.0f, f, 2.0f * f});
    }

    public float getIntensity() {
        return this.mIntensity;
    }
}
