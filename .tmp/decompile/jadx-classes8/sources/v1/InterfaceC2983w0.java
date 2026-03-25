package v1;

import j2.h;
import j2.w;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: mr.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdSquareButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lmr/w0;", "Lmr/I;", "a", "b", "c", "d", "Lmr/w0$a;", "Lmr/w0$b;", "Lmr/w0$c;", "Lmr/w0$d;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2983w0 extends I {

    /* JADX INFO: renamed from: mr.w0$a */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lmr/w0$a;", "Lmr/w0;", "<init>", "()V", "Lj2/h;", "b", "F", "a", "()F", "cornerRadius", "c", "horizontalPadding", "d", "verticalPadding", "Lj2/v;", "e", "J", "()J", "fontSize", "f", "minHeight", "g", "iconPadding", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements InterfaceC2983w0 {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final float cornerRadius;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final float verticalPadding;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final float iconPadding;
        public static final a a = new a();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final float horizontalPadding = h.g(20);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final long fontSize = w.h(15);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final float minHeight = h.g(48);

        static {
            float f = 6;
            cornerRadius = h.g(f);
            verticalPadding = h.g(f);
            iconPadding = h.g(f);
        }

        @Override // v1.I
        public float a() {
            return cornerRadius;
        }

        @Override // v1.I
        public float b() {
            return minHeight;
        }

        @Override // v1.I
        public float c() {
            return horizontalPadding;
        }

        @Override // v1.I
        public float d() {
            return verticalPadding;
        }

        @Override // v1.I
        public long e() {
            return fontSize;
        }

        @Override // v1.I
        public float f() {
            return iconPadding;
        }
    }

    /* JADX INFO: renamed from: mr.w0$b */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lmr/w0$b;", "Lmr/w0;", "<init>", "()V", "Lj2/h;", "b", "F", "a", "()F", "cornerRadius", "c", "horizontalPadding", "d", "verticalPadding", "Lj2/v;", "e", "J", "()J", "fontSize", "f", "minHeight", "g", "iconPadding", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements InterfaceC2983w0 {
        public static final b a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final float cornerRadius = h.g(6);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final float horizontalPadding = h.g(18);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final float verticalPadding = h.g(3);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final long fontSize = w.h(14);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final float minHeight = h.g(38);

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final float iconPadding = h.g(5);

        @Override // v1.I
        public float a() {
            return cornerRadius;
        }

        @Override // v1.I
        public float b() {
            return minHeight;
        }

        @Override // v1.I
        public float c() {
            return horizontalPadding;
        }

        @Override // v1.I
        public float d() {
            return verticalPadding;
        }

        @Override // v1.I
        public long e() {
            return fontSize;
        }

        @Override // v1.I
        public float f() {
            return iconPadding;
        }
    }

    /* JADX INFO: renamed from: mr.w0$c */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lmr/w0$c;", "Lmr/w0;", "<init>", "()V", "Lj2/h;", "b", "F", "a", "()F", "cornerRadius", "c", "horizontalPadding", "d", "verticalPadding", "Lj2/v;", "e", "J", "()J", "fontSize", "f", "minHeight", "g", "iconPadding", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements InterfaceC2983w0 {
        public static final c a = new c();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final float cornerRadius = h.g(5);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final float horizontalPadding = h.g(12);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final float verticalPadding = h.g(1);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final long fontSize = w.h(13);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final float minHeight = h.g(32);

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final float iconPadding = h.g(4);

        @Override // v1.I
        public float a() {
            return cornerRadius;
        }

        @Override // v1.I
        public float b() {
            return minHeight;
        }

        @Override // v1.I
        public float c() {
            return horizontalPadding;
        }

        @Override // v1.I
        public float d() {
            return verticalPadding;
        }

        @Override // v1.I
        public long e() {
            return fontSize;
        }

        @Override // v1.I
        public float f() {
            return iconPadding;
        }
    }

    /* JADX INFO: renamed from: mr.w0$d */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0013\u0010\b¨\u0006\u0017"}, d2 = {"Lmr/w0$d;", "Lmr/w0;", "<init>", "()V", "Lj2/h;", "b", "F", "a", "()F", "cornerRadius", "c", "horizontalPadding", "d", "verticalPadding", "Lj2/v;", "e", "J", "()J", "fontSize", "f", "minHeight", "g", "iconPadding", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements InterfaceC2983w0 {
        public static final d a = new d();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final float cornerRadius = h.g(5);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final float horizontalPadding = h.g(9);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final float verticalPadding = h.g(1);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final long fontSize = w.h(12);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final float minHeight = h.g(28);

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final float iconPadding = h.g(3);

        @Override // v1.I
        public float a() {
            return cornerRadius;
        }

        @Override // v1.I
        public float b() {
            return minHeight;
        }

        @Override // v1.I
        public float c() {
            return horizontalPadding;
        }

        @Override // v1.I
        public float d() {
            return verticalPadding;
        }

        @Override // v1.I
        public long e() {
            return fontSize;
        }

        @Override // v1.I
        public float f() {
            return iconPadding;
        }
    }
}
