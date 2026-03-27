package Ar;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TdSnackBarData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eBG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"LAr/i;", "", "", "contentString", "LAr/m;", "thumbnail", "actionString", "Lkotlin/Function0;", "", "action", "LAr/i$a;", "referrer", "<init>", "(Ljava/lang/String;LAr/m;Ljava/lang/String;Lkotlin/jvm/functions/Function0;LAr/i$a;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "LAr/m;", "e", "()LAr/m;", "d", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "LAr/i$a;", "()LAr/i$a;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String contentString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final m thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String actionString;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function0<Unit> action;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Referrer referrer;

    /* JADX INFO: renamed from: Ar.i$a, reason: from toString */
    /* JADX INFO: compiled from: TdSnackBarData.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"LAr/i$a;", "", "", "referrer", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Referrer {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String referrer;

        public Referrer(String str) {
            Intrinsics.j(str, "referrer");
            this.referrer = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getReferrer() {
            return this.referrer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Referrer) && Intrinsics.e(this.referrer, ((Referrer) other).referrer);
        }

        public int hashCode() {
            return this.referrer.hashCode();
        }

        public String toString() {
            return "Referrer(referrer=" + this.referrer + ")";
        }
    }

    public i() {
        this(null, null, null, null, null, 31, null);
    }

    public final Function0<Unit> a() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getActionString() {
        return this.actionString;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContentString() {
        return this.contentString;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Referrer getReferrer() {
        return this.referrer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final m getThumbnail() {
        return this.thumbnail;
    }

    public i(String str, m mVar, String str2, Function0<Unit> function0, Referrer referrer) {
        Intrinsics.j(str, "contentString");
        this.contentString = str;
        this.thumbnail = mVar;
        this.actionString = str2;
        this.action = function0;
        this.referrer = referrer;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ i(java.lang.String r2, Ar.m r3, java.lang.String r4, kotlin.jvm.functions.Function0 r5, Ar.i.Referrer r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lc
            r3 = r0
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L11
            r4 = r0
        L11:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            r5 = r0
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ar.i.<init>(java.lang.String, Ar.m, java.lang.String, kotlin.jvm.functions.Function0, Ar.i$a, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
