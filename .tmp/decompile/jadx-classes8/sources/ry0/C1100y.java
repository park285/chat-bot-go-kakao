package ry0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Ur.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SquircleUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018¨\u0006#"}, d2 = {"LUr/y;", "", "<init>", "()V", "Landroid/graphics/Path;", "path", "", "width", "height", "extraScale", "c", "(Landroid/graphics/Path;FFF)Landroid/graphics/Path;", "", "a", "(II)Landroid/graphics/Path;", "type", "b", "(I)Landroid/graphics/Path;", "d", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "factory", "", "Landroid/graphics/PointF;", "[Landroid/graphics/PointF;", "POINTS_RIGHT_BEHIND", "POINT_2_UP", "e", "POINTS_3_LEFT_BOTTOM", "f", "EXTRA", "g", "POINTS_3_RIGHT_BOTTOM", "h", "POINTS_WHOLE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1100y {
    public static final C1100y a = new C1100y();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SparseArray<Path> factory = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final PointF[] POINTS_RIGHT_BEHIND = {new PointF(5.0295334f, 29.660559f), new PointF(7.855174f, 27.023523f), new PointF(9.0f, 22.659832f), new PointF(9.0f, 16.0f), new PointF(9.0f, 9.340168f), new PointF(7.855174f, 4.9764776f), new PointF(5.0295334f, 2.3394415f), new PointF(7.543037f, 0.6952579f), new PointF(11.115303f, 0.0f), new PointF(16.0f, 0.0f), new PointF(27.884445f, 0.0f), new PointF(32.0f, 4.115556f), new PointF(32.0f, 16.0f), new PointF(32.0f, 27.884445f), new PointF(27.884445f, 32.0f), new PointF(16.0f, 32.0f), new PointF(11.115303f, 32.0f), new PointF(7.543037f, 31.304743f), new PointF(5.0295334f, 29.660559f)};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final PointF[] POINT_2_UP = {new PointF(383.816f, 206.345f), new PointF(270.335f, 215.99f), new PointF(215.891f, 271.217f), new PointF(206.341f, 383.816f), new PointF(201.668f, 383.939f), new PointF(196.888f, 383.999f), new PointF(192.0f, 383.999f), new PointF(50.667f, 383.999f), new PointF(0.0f, 333.332f), new PointF(0.0f, 191.999f), new PointF(0.0f, 55.999f), new PointF(50.6667f, -0.001f), new PointF(192.0f, -0.001f), new PointF(333.333f, -0.001f), new PointF(384.0f, 50.6657f), new PointF(384.0f, 191.999f), new PointF(384.0f, 196.889f), new PointF(383.939f, 201.67f), new PointF(383.816f, 206.344f)};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final PointF[] POINTS_3_LEFT_BOTTOM = {new PointF(189.123f, 0.0f), new PointF(221.469f, 38.9616f), new PointF(273.006f, 58.1043f), new PointF(347.337f, 61.0344f), new PointF(330.268f, 94.6682f), new PointF(322.234f, 138.05f), new PointF(322.234f, 191.997f), new PointF(322.234f, 250.41f), new PointF(330.997f, 296.041f), new PointF(350.0f, 330.369f), new PointF(320.604f, 368.401f), new PointF(270.148f, 384.001f), new PointF(191.806f, 384.001f), new PointF(50.616f, 384.001f), new PointF(0.0f, 333.333f), new PointF(0.0f, 191.998f), new PointF(0.0f, 56.86f), new PointF(49.9738f, 0.71f), new PointF(189.123f, 0.001f)};

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final PointF[] EXTRA = {new PointF(384.0f, 191.997f)};

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final PointF[] POINTS_3_RIGHT_BOTTOM = {new PointF(194.686f, 0.0f), new PointF(333.976f, 0.642036f), new PointF(384.0f, 51.5603f), new PointF(384.0f, 191.997f), new PointF(384.0f, 333.333f), new PointF(333.333f, 384.0f), new PointF(192.0f, 384.0f), new PointF(50.667f, 384.0f), new PointF(0.0f, 333.333f), new PointF(0.0f, 191.997f), new PointF(0.0f, 134.912f), new PointF(8.92644f, 91.921f), new PointF(29.7373f, 61.25f), new PointF(107.69f, 59.2053f), new PointF(161.362f, 40.0991f), new PointF(194.686f, -2.0E-4f)};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final PointF[] POINTS_WHOLE = {new PointF(270.0f, 540.0f), new PointF(71.251f, 540.0f), new PointF(0.0f, 468.754f), new PointF(0.0f, 270.0f), new PointF(0.0f, 71.2511f), new PointF(71.2511f, 0.0f), new PointF(270.0f, 0.0f), new PointF(468.754f, 0.0f), new PointF(540.0f, 71.2511f), new PointF(540.0f, 270.0f), new PointF(540.0f, 468.754f), new PointF(468.754f, 540.0f), new PointF(270.0f, 540.0f)};
    public static final int i = 8;

    @JvmStatic
    public static final Path a(int width, int height) {
        Matrix matrix = new Matrix();
        int iMin = Math.min(width, height);
        RectF rectF = new RectF();
        Path path = new Path();
        path.set(b(0));
        path.computeBounds(rectF, true);
        float f = iMin;
        matrix.setScale(f / rectF.width(), f / rectF.height());
        path.close();
        path.transform(matrix);
        return path;
    }

    @JvmStatic
    public static final Path b(int type) {
        SparseArray<Path> sparseArray = factory;
        Path pathD = sparseArray.get(type);
        if (pathD == null) {
            pathD = a.d(type);
            sparseArray.put(type, pathD);
        }
        return pathD;
    }

    @JvmStatic
    public static final Path c(Path path, float width, float height, float extraScale) {
        Intrinsics.j(path, "path");
        RectF rectF = new RectF();
        Matrix matrix = new Matrix();
        float fMin = Math.min(width, height);
        path.computeBounds(rectF, true);
        float f = 100;
        matrix.setScale(((fMin / rectF.width()) * f) / 100.0f, ((fMin / rectF.height()) * f) / 100.0f);
        matrix.postTranslate(extraScale, extraScale);
        path.transform(matrix);
        return path;
    }

    public final Path d(int type) {
        int i2 = 1;
        PointF[] pointFArr = type != 1 ? type != 2 ? type != 3 ? type != 4 ? POINTS_WHOLE : POINTS_RIGHT_BEHIND : POINTS_3_RIGHT_BOTTOM : POINTS_3_LEFT_BOTTOM : POINT_2_UP;
        Path path = new Path();
        PointF pointF = pointFArr[0];
        path.moveTo(pointF.x, pointF.y);
        int iC = ProgressionUtilKt.c(1, ArraysKt___ArraysKt.I0(pointFArr), 3);
        if (1 <= iC) {
            while (true) {
                PointF pointF2 = pointFArr[i2];
                PointF pointF3 = pointFArr[i2 + 1];
                PointF pointF4 = pointFArr[i2 + 2];
                path.cubicTo(pointF2.x, pointF2.y, pointF3.x, pointF3.y, pointF4.x, pointF4.y);
                if (i2 == iC) {
                    break;
                }
                i2 += 3;
            }
        }
        if (type == 2) {
            PointF[] pointFArr2 = EXTRA;
            PointF pointF5 = pointFArr2[0];
            path.moveTo(pointF5.x, pointF5.y);
            PointF pointF6 = pointFArr2[0];
            path.lineTo(pointF6.x, pointF6.y);
        }
        if (type == 4) {
            path.moveTo(0.0f, 16.0f);
            path.lineTo(0.0f, 16.0f);
        }
        path.close();
        return path;
    }
}
