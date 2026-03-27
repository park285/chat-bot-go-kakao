package ry0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.LruCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: Ur.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SquircleCache.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0015\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006 "}, d2 = {"LUr/x;", "", "<init>", "()V", "Landroid/graphics/RectF;", "destRect", "", "border", "Landroid/graphics/Path;", "e", "(Landroid/graphics/RectF;I)Landroid/graphics/Path;", "", "Landroid/graphics/PointF;", "b", "Lkotlin/Lazy;", "f", "()[Landroid/graphics/PointF;", "POINTS_WHOLE", "c", "h", "()Landroid/graphics/Path;", "rawPath", "d", "g", "()Landroid/graphics/RectF;", "rawBound", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "matrix", "Ur/x$a", "LUr/x$a;", "cache", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1099x {
    public static final C1099x a = new C1099x();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy POINTS_WHOLE = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ur.u
        public final Object invoke() {
            return C1099x.d();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy rawPath = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ur.v
        public final Object invoke() {
            return C1099x.j();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy rawBound = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ur.w
        public final Object invoke() {
            return C1099x.i();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Matrix matrix = new Matrix();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final a cache = new a();
    public static final int g = 8;

    /* JADX INFO: renamed from: Ur.x$a */
    /* JADX INFO: compiled from: SquircleCache.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ur/x$a", "Landroid/util/LruCache;", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", "key", "value", "", "a", "(Landroid/graphics/RectF;Landroid/graphics/Path;)I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends LruCache<RectF, Path> {
        public a() {
            super(50);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(RectF key, Path value) {
            return 1;
        }
    }

    public static final PointF[] d() {
        return new PointF[]{new PointF(270.0f, 540.0f), new PointF(71.251f, 540.0f), new PointF(0.0f, 468.754f), new PointF(0.0f, 270.0f), new PointF(0.0f, 78.748f), new PointF(71.2511f, 0.0f), new PointF(270.0f, 0.0f), new PointF(468.754f, 0.0f), new PointF(540.0f, 71.2511f), new PointF(540.0f, 270.0f), new PointF(540.0f, 468.754f), new PointF(468.754f, 540.0f), new PointF(270.0f, 540.0f)};
    }

    public static final RectF i() {
        RectF rectF = new RectF();
        a.h().computeBounds(rectF, true);
        return rectF;
    }

    public static final Path j() {
        Path path = new Path();
        C1099x c1099x = a;
        path.moveTo(c1099x.f()[0].x, c1099x.f()[1].y);
        int iC = ProgressionUtilKt.c(1, ArraysKt___ArraysKt.I0(c1099x.f()), 3);
        if (1 <= iC) {
            int i = 1;
            while (true) {
                C1099x c1099x2 = a;
                PointF pointF = c1099x2.f()[i];
                PointF pointF2 = c1099x2.f()[i + 1];
                PointF pointF3 = c1099x2.f()[i + 2];
                path.cubicTo(pointF.x, pointF.y, pointF2.x, pointF2.y, pointF3.x, pointF3.y);
                if (i == iC) {
                    break;
                }
                i += 3;
            }
        }
        path.close();
        return path;
    }

    public final Path e(RectF destRect, int border) {
        Path path;
        Intrinsics.j(destRect, "destRect");
        if (border > 0) {
            float f = border / 2;
            destRect.inset(f, f);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        a aVar = cache;
        Path path2 = aVar.get(destRect);
        objectRef.C = path2;
        if (path2 == null) {
            Matrix matrix2 = matrix;
            synchronized (matrix2) {
                C1099x c1099x = a;
                matrix2.setRectToRect(c1099x.g(), destRect, Matrix.ScaleToFit.CENTER);
                path = new Path(c1099x.h());
                path.transform(matrix2);
                objectRef.C = path;
                Unit unit = Unit.a;
            }
            aVar.put(destRect, path);
        }
        Object obj = objectRef.C;
        Intrinsics.i(obj, "element");
        return (Path) obj;
    }

    public final PointF[] f() {
        return (PointF[]) POINTS_WHOLE.getValue();
    }

    public final RectF g() {
        return (RectF) rawBound.getValue();
    }

    public final Path h() {
        return (Path) rawPath.getValue();
    }
}
