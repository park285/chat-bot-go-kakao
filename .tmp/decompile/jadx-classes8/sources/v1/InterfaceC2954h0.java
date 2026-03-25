package v1;

import S2.j;
import kotlin.Metadata;

/* JADX INFO: renamed from: mr.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdProgressIndicator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bg\u0018\u00002\u00020\u0001:\u0006\u0010\u000b\u000e\u0011\u0012\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0013"}, d2 = {"Lmr/h0;", "", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "b", "()Z", "indeterminate", "", "a", "()I", "indicatorColor", "c", "trackColor", "d", "e", "f", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2954h0 {

    /* JADX INFO: renamed from: mr.h0$a */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$a;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements InterfaceC2954h0 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = false;
        public static final a a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Circle;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = m00.b.l;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.a0;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    /* JADX INFO: renamed from: mr.h0$b */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$b;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC2954h0 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = false;
        public static final b a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Circle;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = j.L1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.A1;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    /* JADX INFO: renamed from: mr.h0$c */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$c;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC2954h0 {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = false;
        public static final c a = new c();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Linear;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = j.y0;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.B2;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    /* JADX INFO: renamed from: mr.h0$d */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$d;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC2954h0 {
        public static final d a = new d();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Circle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = true;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = m00.b.l;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.B2;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    /* JADX INFO: renamed from: mr.h0$e */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$e;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements InterfaceC2954h0 {
        public static final e a = new e();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Circle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = true;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = j.Y0;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.B2;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    /* JADX INFO: renamed from: mr.h0$f */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0017"}, d2 = {"Lmr/h0$f;", "Lmr/h0;", "<init>", "()V", "Lmr/i0;", "b", "Lmr/i0;", "getType", "()Lmr/i0;", "type", "", "c", "Z", "()Z", "indeterminate", "", "d", "I", "a", "()I", "indicatorColor", "e", "trackColor", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements InterfaceC2954h0 {
        public static final f a = new f();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final EnumC2956i0 type = EnumC2956i0.Circle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean indeterminate = true;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final int indicatorColor = j.L1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final int trackColor = j.B2;

        @Override // v1.InterfaceC2954h0
        public int a() {
            return indicatorColor;
        }

        @Override // v1.InterfaceC2954h0
        public boolean b() {
            return indeterminate;
        }

        @Override // v1.InterfaceC2954h0
        public int c() {
            return trackColor;
        }

        @Override // v1.InterfaceC2954h0
        public EnumC2956i0 getType() {
            return type;
        }
    }

    int a();

    boolean b();

    int c();

    EnumC2956i0 getType();
}
