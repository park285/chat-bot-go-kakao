package an;

import com.kakao.talk.bubble.log.LogItem;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.TalkShareService;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1147l;
import ry0.C2730t;

/* JADX INFO: renamed from: an.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJG\u0010\u001c\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lan/i;", "", "<init>", "()V", "Lan/i$a;", "logType", "Lhp/t;", "chatRoom", "", "chatLogId", "", "chatMessageType", "", "isSender", "", "clickUrl", "Lan/i$b;", "logData", "Lkotlin/Function0;", "", "onSuccess", "d", "(Lan/i$a;Lhp/t;Ljava/lang/Long;ILjava/lang/Boolean;Ljava/lang/String;Lan/i$b;Lkotlin/jvm/functions/Function0;)V", "Lcom/kakao/talk/bubble/log/LogItem;", "logItem", "c", "(Lan/i$a;Lhp/t;Lcom/kakao/talk/bubble/log/LogItem;)V", "clickPos", "a", "(JILjava/lang/Boolean;Ljava/lang/String;Lan/i$b;Ljava/lang/String;)Lcom/kakao/talk/bubble/log/LogItem;", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1587i {
    public static final C1587i a = new C1587i();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: an.i$a */
    /* JADX INFO: compiled from: UniversalLog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lan/i$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "VIEW", "CLICK", "SHARE", "C_VIEW", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String value;
        public static final a VIEW = new a("VIEW", 0, "vimp");
        public static final a CLICK = new a("CLICK", 1, "click");
        public static final a SHARE = new a("SHARE", 2, "share");
        public static final a C_VIEW = new a("C_VIEW", 3, "cview");

        private static final /* synthetic */ a[] $values() {
            return new a[]{VIEW, CLICK, SHARE, C_VIEW};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: an.i$b, reason: from toString */
    /* JADX INFO: compiled from: UniversalLog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001f\u0010\u000fR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f¨\u0006#"}, d2 = {"Lan/i$b;", "", "", "sid", "did", "sdid", "tdid", "vendor", "referrer", "extra", "tid", "cid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "b", "c", "e", "d", "g", "i", "setReferrer", "(Ljava/lang/String;)V", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UniversalLogData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String did;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String sdid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String tdid;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String vendor;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public String referrer;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String extra;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final String tid;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final String cid;

        public UniversalLogData() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCid() {
            return this.cid;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDid() {
            return this.did;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getExtra() {
            return this.extra;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getReferrer() {
            return this.referrer;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSdid() {
            return this.sdid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UniversalLogData)) {
                return false;
            }
            UniversalLogData universalLogData = (UniversalLogData) other;
            return Intrinsics.e(this.sid, universalLogData.sid) && Intrinsics.e(this.did, universalLogData.did) && Intrinsics.e(this.sdid, universalLogData.sdid) && Intrinsics.e(this.tdid, universalLogData.tdid) && Intrinsics.e(this.vendor, universalLogData.vendor) && Intrinsics.e(this.referrer, universalLogData.referrer) && Intrinsics.e(this.extra, universalLogData.extra) && Intrinsics.e(this.tid, universalLogData.tid) && Intrinsics.e(this.cid, universalLogData.cid);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSid() {
            return this.sid;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTdid() {
            return this.tdid;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getTid() {
            return this.tid;
        }

        public int hashCode() {
            String str = this.sid;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.did;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sdid;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tdid;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.vendor;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.referrer;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.extra;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.tid;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.cid;
            return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getVendor() {
            return this.vendor;
        }

        public String toString() {
            return "UniversalLogData(sid=" + this.sid + ", did=" + this.did + ", sdid=" + this.sdid + ", tdid=" + this.tdid + ", vendor=" + this.vendor + ", referrer=" + this.referrer + ", extra=" + this.extra + ", tid=" + this.tid + ", cid=" + this.cid + ")";
        }

        public UniversalLogData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.sid = str;
            this.did = str2;
            this.sdid = str3;
            this.tdid = str4;
            this.vendor = str5;
            this.referrer = str6;
            this.extra = str7;
            this.tid = str8;
            this.cid = str9;
        }

        public /* synthetic */ UniversalLogData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
        }
    }

    public static /* synthetic */ LogItem b(C1587i c1587i, long j, int i, Boolean bool, String str, UniversalLogData universalLogData, String str2, int i2, Object obj) {
        return c1587i.a(j, i, bool, str, universalLogData, (i2 & 32) != 0 ? null : str2);
    }

    public final LogItem a(long chatLogId, int chatMessageType, Boolean isSender, String clickUrl, UniversalLogData logData, String clickPos) {
        String cid;
        String tid;
        String extra;
        String referrer;
        String vendor;
        String tdid;
        String sdid;
        String did;
        String sid;
        String str = (logData == null || (sid = logData.getSid()) == null || StringsKt__StringsKt.z0(sid)) ? null : sid;
        String str2 = (logData == null || (did = logData.getDid()) == null || StringsKt__StringsKt.z0(did)) ? null : did;
        String str3 = (logData == null || (sdid = logData.getSdid()) == null || StringsKt__StringsKt.z0(sdid)) ? null : sdid;
        String str4 = (logData == null || (tdid = logData.getTdid()) == null || StringsKt__StringsKt.z0(tdid)) ? null : tdid;
        String str5 = (logData == null || (vendor = logData.getVendor()) == null || StringsKt__StringsKt.z0(vendor)) ? null : vendor;
        return new LogItem(str, isSender != null ? isSender.booleanValue() : false, chatMessageType, (String) null, str2, str3, str4, clickUrl, (logData == null || (referrer = logData.getReferrer()) == null || StringsKt__StringsKt.z0(referrer)) ? null : referrer, (clickPos == null || StringsKt__StringsKt.z0(clickPos)) ? null : clickPos, 0, (String) null, str5, System.currentTimeMillis(), String.valueOf(chatLogId), C1581c.a.a(5), (String) null, 0L, 0L, (logData == null || (extra = logData.getExtra()) == null || StringsKt__StringsKt.z0(extra)) ? null : extra, (logData == null || (tid = logData.getTid()) == null || StringsKt__StringsKt.z0(tid)) ? null : tid, (logData == null || (cid = logData.getCid()) == null || StringsKt__StringsKt.z0(cid)) ? null : cid, 461832, (DefaultConstructorMarker) null);
    }

    public final void c(a logType, C2730t chatRoom, LogItem logItem) {
        Intrinsics.j(logType, "logType");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(logItem, "logItem");
        if (C1147l.c(Kp.b.a).b().t()) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a(logType.getValue(), chatRoom, kotlin.collections.i.listOf(logItem))).j0(FP.b.Companion.a());
        }
    }

    public final void d(a logType, C2730t chatRoom, Long chatLogId, int chatMessageType, Boolean isSender, String clickUrl, UniversalLogData logData, Function0<Unit> onSuccess) {
        Intrinsics.j(logType, "logType");
        Intrinsics.j(chatRoom, "chatRoom");
        if (C1147l.c(Kp.b.a).b().t()) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a(logType.getValue(), chatRoom, kotlin.collections.i.listOf(b(this, chatLogId != null ? chatLogId.longValue() : 0L, chatMessageType, isSender, clickUrl, logData, null, 32, null)))).j0(new c(onSuccess, FP.e.f.a().c()));
        }
    }

    /* JADX INFO: renamed from: an.i$c */
    /* JADX INFO: compiled from: UniversalLog.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"an/i$c", "LFP/b;", "Ljava/lang/Void;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "aVoid", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Ljava/lang/Void;)V", "Lretrofit2/d;", "call", "", "t", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends FP.b<Void> {
        public final /* synthetic */ Function0<Unit> C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, FP.e eVar) {
            super(eVar);
            this.C = function0;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, Void aVoid) throws Throwable {
            Intrinsics.j(status, "status");
            Function0<Unit> function0 = this.C;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public void onFailure(retrofit2.d<Void> call, Throwable t) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t, "t");
        }

        public void onFailed() {
        }
    }
}
