package wn;

import android.widget.ImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UniversalStyleData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0002\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwn/g;", "override", "a", "(Lwn/g;Lwn/g;)Lwn/g;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h {
    public static final UniversalStyleData a(UniversalStyleData universalStyleData, UniversalStyleData universalStyleData2) {
        if (universalStyleData2 == null) {
            return universalStyleData;
        }
        if (universalStyleData == null) {
            return universalStyleData2;
        }
        String radius = universalStyleData2.getRadius();
        if (radius == null) {
            radius = universalStyleData.getRadius();
        }
        String str = radius;
        String borderColor = universalStyleData2.getBorderColor();
        if (borderColor == null) {
            borderColor = universalStyleData.getBorderColor();
        }
        String str2 = borderColor;
        String backgroundColor = universalStyleData2.getBackgroundColor();
        if (backgroundColor == null) {
            backgroundColor = universalStyleData.getBackgroundColor();
        }
        String str3 = backgroundColor;
        Float fValueOf = Float.valueOf(universalStyleData2.getOpacity());
        if (fValueOf.floatValue() == 1.0f) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : universalStyleData.getOpacity();
        String lineType = universalStyleData2.getLineType();
        if (Intrinsics.e(lineType, "solid")) {
            lineType = null;
        }
        if (lineType == null) {
            lineType = universalStyleData.getLineType();
        }
        String color = universalStyleData2.getColor();
        if (color == null) {
            color = universalStyleData.getColor();
        }
        String fontSize = universalStyleData2.getFontSize();
        if (Intrinsics.e(fontSize, "@fM")) {
            fontSize = null;
        }
        if (fontSize == null) {
            fontSize = universalStyleData.getFontSize();
        }
        Float maxFontSize = universalStyleData2.getMaxFontSize();
        if (maxFontSize == null) {
            maxFontSize = universalStyleData.getMaxFontSize();
        }
        Float minFontSize = universalStyleData2.getMinFontSize();
        if (minFontSize == null) {
            minFontSize = universalStyleData.getMinFontSize();
        }
        Integer textAlign = universalStyleData2.getTextAlign();
        if (textAlign == null) {
            textAlign = universalStyleData.getTextAlign();
        }
        Float maxLine = universalStyleData2.getMaxLine();
        if (maxLine == null) {
            maxLine = universalStyleData.getMaxLine();
        }
        ImageView.ScaleType scaleType = universalStyleData2.getScaleType();
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            scaleType = null;
        }
        if (scaleType == null) {
            scaleType = universalStyleData.getScaleType();
        }
        Float fValueOf2 = Float.valueOf(universalStyleData2.getMaxRatio());
        Float f = fValueOf2.floatValue() == 1.0f ? null : fValueOf2;
        float fFloatValue2 = f != null ? f.floatValue() : universalStyleData.getMaxRatio();
        List<String> listQ = universalStyleData2.q();
        if (listQ == null) {
            listQ = universalStyleData.q();
        }
        UniversalTextConfigData textListT = universalStyleData2.getTextListT();
        if (textListT == null) {
            textListT = universalStyleData.getTextListT();
        }
        UniversalTextConfigData universalTextConfigData = textListT;
        UniversalTextConfigData textListD = universalStyleData2.getTextListD();
        if (textListD == null) {
            textListD = universalStyleData.getTextListD();
        }
        return universalStyleData.a(str, str2, str3, fFloatValue, lineType, color, fontSize, maxFontSize, minFontSize, textAlign, maxLine, scaleType, fFloatValue2, listQ, universalTextConfigData, textListD);
    }
}
