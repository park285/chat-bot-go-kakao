package com.kakao.talk.bubble.log;

import My0.o;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: LogItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\ba\b\u0087\b\u0018\u0000 \u0087\u00012\u00020\u0001:\u00031\u0087\u0001B\u0083\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u001dBë\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001c\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b6\u00107\u001a\u0004\b3\u0010+\"\u0004\b4\u00105R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b>\u00107\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bD\u00107\u001a\u0004\bA\u0010-\"\u0004\bB\u0010CR*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u00102\u0012\u0004\bH\u00107\u001a\u0004\bF\u0010+\"\u0004\bG\u00105R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u00102\u0012\u0004\bL\u00107\u001a\u0004\bJ\u0010+\"\u0004\bK\u00105R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u00102\u0012\u0004\bP\u00107\u001a\u0004\bN\u0010+\"\u0004\bO\u00105R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u00102\u0012\u0004\bT\u00107\u001a\u0004\bR\u0010+\"\u0004\bS\u00105R*\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bO\u00102\u0012\u0004\bV\u00107\u001a\u0004\bU\u0010+\"\u0004\bE\u00105R*\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u00102\u0012\u0004\bX\u00107\u001a\u0004\bW\u0010+\"\u0004\bQ\u00105R*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u00102\u0012\u0004\bZ\u00107\u001a\u0004\bY\u0010+\"\u0004\b?\u00105R(\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b[\u0010@\u0012\u0004\b]\u00107\u001a\u0004\b\\\u0010-\"\u0004\b1\u0010CR*\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b^\u00102\u0012\u0004\ba\u00107\u001a\u0004\b_\u0010+\"\u0004\b`\u00105R*\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u00102\u0012\u0004\bc\u00107\u001a\u0004\bb\u0010+\"\u0004\b^\u00105R(\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bd\u0010e\u0012\u0004\bi\u00107\u001a\u0004\bf\u0010g\"\u0004\b[\u0010hR*\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bj\u00102\u0012\u0004\bl\u00107\u001a\u0004\bk\u0010+\"\u0004\b8\u00105R*\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bm\u00102\u0012\u0004\bo\u00107\u001a\u0004\bn\u0010+\"\u0004\bI\u00105R*\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bp\u00102\u0012\u0004\br\u00107\u001a\u0004\bq\u0010+\"\u0004\bM\u00105R(\u0010\u0017\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bs\u0010e\u0012\u0004\bv\u00107\u001a\u0004\bt\u0010g\"\u0004\bu\u0010hR(\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bw\u0010e\u0012\u0004\bz\u00107\u001a\u0004\bx\u0010g\"\u0004\by\u0010hR*\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b{\u00102\u0012\u0004\b~\u00107\u001a\u0004\b|\u0010+\"\u0004\b}\u00105R-\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\b\u007f\u00102\u0012\u0005\b\u0082\u0001\u00107\u001a\u0005\b\u0080\u0001\u0010+\"\u0005\b\u0081\u0001\u00105R.\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0083\u0001\u00102\u0012\u0005\b\u0086\u0001\u00107\u001a\u0005\b\u0084\u0001\u0010+\"\u0005\b\u0085\u0001\u00105¨\u0006\u0088\u0001"}, d2 = {"Lcom/kakao/talk/bubble/log/LogItem;", "", "", "serviceId", "", "sender", "", "chatType", "template", "docId", "subDocId", "tagDocId", "clickUrl", "referrer", "clickPos", "cardPos", "clickUid", "vendor", "", "timeStamp", "chatLogId", "logToken", "pollType", "viewableStart", "viewableEnd", "extra", "tid", "lid", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "m", "(Lcom/kakao/talk/bubble/log/LogItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getServiceId", "setServiceId", "(Ljava/lang/String;)V", "getServiceId$annotations", "()V", "b", "Z", "getSender", "()Z", "setSender", "(Z)V", "getSender$annotations", "c", "I", "getChatType", "setChatType", "(I)V", "getChatType$annotations", "d", "getTemplate", "j", "getTemplate$annotations", "e", "getDocId", "setDocId", "getDocId$annotations", "f", "getSubDocId", "h", "getSubDocId$annotations", "g", "getTagDocId", "i", "getTagDocId$annotations", "getClickUrl", "getClickUrl$annotations", "getReferrer", "getReferrer$annotations", "getClickPos", "getClickPos$annotations", "k", "getCardPos", "getCardPos$annotations", "l", "getClickUid", "setClickUid", "getClickUid$annotations", "getVendor", "getVendor$annotations", "n", "J", "getTimeStamp", "()J", "(J)V", "getTimeStamp$annotations", "o", "getChatLogId", "getChatLogId$annotations", "p", "getLogToken", "getLogToken$annotations", "q", "getPollType", "getPollType$annotations", "r", "getViewableStart", "setViewableStart", "getViewableStart$annotations", "s", "getViewableEnd", "setViewableEnd", "getViewableEnd$annotations", "t", "getExtra", "setExtra", "getExtra$annotations", "u", "getTid", "setTid", "getTid$annotations", "v", "getLid", "setLid", "getLid$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LogItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int w = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String serviceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean sender;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int chatType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String template;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String docId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String subDocId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String tagDocId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String clickUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String referrer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String clickPos;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int cardPos;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String clickUid;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String vendor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public long timeStamp;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String chatLogId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String logToken;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public String pollType;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public long viewableStart;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public long viewableEnd;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public String extra;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public String tid;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public String lid;

    /* JADX INFO: compiled from: LogItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/log/LogItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/log/LogItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<LogItem> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LogItem() {
        this((String) null, false, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, 0L, (String) null, (String) null, (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4194303, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void m(LogItem self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.serviceId != null) {
            output.z(serialDesc, 0, Y0.a, self.serviceId);
        }
        if (output.o(serialDesc, 1) || self.sender) {
            output.m(serialDesc, 1, self.sender);
        }
        if (output.o(serialDesc, 2) || self.chatType != 0) {
            output.l(serialDesc, 2, self.chatType);
        }
        if (output.o(serialDesc, 3) || self.template != null) {
            output.z(serialDesc, 3, Y0.a, self.template);
        }
        if (output.o(serialDesc, 4) || self.docId != null) {
            output.z(serialDesc, 4, Y0.a, self.docId);
        }
        if (output.o(serialDesc, 5) || self.subDocId != null) {
            output.z(serialDesc, 5, Y0.a, self.subDocId);
        }
        if (output.o(serialDesc, 6) || self.tagDocId != null) {
            output.z(serialDesc, 6, Y0.a, self.tagDocId);
        }
        if (output.o(serialDesc, 7) || self.clickUrl != null) {
            output.z(serialDesc, 7, Y0.a, self.clickUrl);
        }
        if (output.o(serialDesc, 8) || self.referrer != null) {
            output.z(serialDesc, 8, Y0.a, self.referrer);
        }
        if (output.o(serialDesc, 9) || self.clickPos != null) {
            output.z(serialDesc, 9, Y0.a, self.clickPos);
        }
        if (output.o(serialDesc, 10) || self.cardPos != 0) {
            output.l(serialDesc, 10, self.cardPos);
        }
        if (output.o(serialDesc, 11) || self.clickUid != null) {
            output.z(serialDesc, 11, Y0.a, self.clickUid);
        }
        if (output.o(serialDesc, 12) || self.vendor != null) {
            output.z(serialDesc, 12, Y0.a, self.vendor);
        }
        if (output.o(serialDesc, 13) || self.timeStamp != 0) {
            output.s(serialDesc, 13, self.timeStamp);
        }
        if (output.o(serialDesc, 14) || self.chatLogId != null) {
            output.z(serialDesc, 14, Y0.a, self.chatLogId);
        }
        if (output.o(serialDesc, 15) || self.logToken != null) {
            output.z(serialDesc, 15, Y0.a, self.logToken);
        }
        if (output.o(serialDesc, 16) || self.pollType != null) {
            output.z(serialDesc, 16, Y0.a, self.pollType);
        }
        if (output.o(serialDesc, 17) || self.viewableStart != 0) {
            output.s(serialDesc, 17, self.viewableStart);
        }
        if (output.o(serialDesc, 18) || self.viewableEnd != 0) {
            output.s(serialDesc, 18, self.viewableEnd);
        }
        if (output.o(serialDesc, 19) || self.extra != null) {
            output.z(serialDesc, 19, Y0.a, self.extra);
        }
        if (output.o(serialDesc, 20) || self.tid != null) {
            output.z(serialDesc, 20, Y0.a, self.tid);
        }
        if (!output.o(serialDesc, 21) && self.lid == null) {
            return;
        }
        output.z(serialDesc, 21, Y0.a, self.lid);
    }

    public final void a(int i) {
        this.cardPos = i;
    }

    public final void b(String str) {
        this.chatLogId = str;
    }

    public final void c(String str) {
        this.clickPos = str;
    }

    public final void d(String str) {
        this.clickUrl = str;
    }

    public final void e(String str) {
        this.logToken = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogItem)) {
            return false;
        }
        LogItem logItem = (LogItem) other;
        return Intrinsics.e(this.serviceId, logItem.serviceId) && this.sender == logItem.sender && this.chatType == logItem.chatType && Intrinsics.e(this.template, logItem.template) && Intrinsics.e(this.docId, logItem.docId) && Intrinsics.e(this.subDocId, logItem.subDocId) && Intrinsics.e(this.tagDocId, logItem.tagDocId) && Intrinsics.e(this.clickUrl, logItem.clickUrl) && Intrinsics.e(this.referrer, logItem.referrer) && Intrinsics.e(this.clickPos, logItem.clickPos) && this.cardPos == logItem.cardPos && Intrinsics.e(this.clickUid, logItem.clickUid) && Intrinsics.e(this.vendor, logItem.vendor) && this.timeStamp == logItem.timeStamp && Intrinsics.e(this.chatLogId, logItem.chatLogId) && Intrinsics.e(this.logToken, logItem.logToken) && Intrinsics.e(this.pollType, logItem.pollType) && this.viewableStart == logItem.viewableStart && this.viewableEnd == logItem.viewableEnd && Intrinsics.e(this.extra, logItem.extra) && Intrinsics.e(this.tid, logItem.tid) && Intrinsics.e(this.lid, logItem.lid);
    }

    public final void f(String str) {
        this.pollType = str;
    }

    public final void g(String str) {
        this.referrer = str;
    }

    public final void h(String str) {
        this.subDocId = str;
    }

    public int hashCode() {
        String str = this.serviceId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.sender)) * 31) + Integer.hashCode(this.chatType)) * 31;
        String str2 = this.template;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.docId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subDocId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagDocId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.clickUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.referrer;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.clickPos;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + Integer.hashCode(this.cardPos)) * 31;
        String str9 = this.clickUid;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.vendor;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + Long.hashCode(this.timeStamp)) * 31;
        String str11 = this.chatLogId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.logToken;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pollType;
        int iHashCode13 = (((((iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31) + Long.hashCode(this.viewableStart)) * 31) + Long.hashCode(this.viewableEnd)) * 31;
        String str14 = this.extra;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.tid;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.lid;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    public final void i(String str) {
        this.tagDocId = str;
    }

    public final void j(String str) {
        this.template = str;
    }

    public final void k(long j) {
        this.timeStamp = j;
    }

    public final void l(String str) {
        this.vendor = str;
    }

    public String toString() {
        return "LogItem { serviceId:" + this.serviceId + ", sender:" + this.sender + ", chatType:" + this.chatType + ", template:" + this.template + ", docId:" + this.docId + ", subDocId:" + this.subDocId + ", tagDocId:" + this.tagDocId + " clickUrl:" + this.clickUrl + ", referrer:" + this.referrer + ", clickPos:" + this.clickPos + ", cardPos:" + this.cardPos + ", clickUid:" + this.clickUid + ", vendor:" + this.vendor + ", timestamp:" + this.timeStamp + ", chatlogid:" + this.chatLogId + ", logtoken:" + this.logToken + ",  pollType:" + this.pollType + " }viewableStart:" + this.viewableStart + ", viewableEnd:" + this.viewableEnd;
    }

    public /* synthetic */ LogItem(int i, String str, boolean z, int i2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, long j, String str11, String str12, String str13, long j2, long j3, String str14, String str15, String str16, T0 t0) {
        if ((i & 1) == 0) {
            this.serviceId = null;
        } else {
            this.serviceId = str;
        }
        if ((i & 2) == 0) {
            this.sender = false;
        } else {
            this.sender = z;
        }
        if ((i & 4) == 0) {
            this.chatType = 0;
        } else {
            this.chatType = i2;
        }
        if ((i & 8) == 0) {
            this.template = null;
        } else {
            this.template = str2;
        }
        if ((i & 16) == 0) {
            this.docId = null;
        } else {
            this.docId = str3;
        }
        if ((i & 32) == 0) {
            this.subDocId = null;
        } else {
            this.subDocId = str4;
        }
        if ((i & 64) == 0) {
            this.tagDocId = null;
        } else {
            this.tagDocId = str5;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.clickUrl = null;
        } else {
            this.clickUrl = str6;
        }
        if ((i & 256) == 0) {
            this.referrer = null;
        } else {
            this.referrer = str7;
        }
        if ((i & 512) == 0) {
            this.clickPos = null;
        } else {
            this.clickPos = str8;
        }
        if ((i & 1024) == 0) {
            this.cardPos = 0;
        } else {
            this.cardPos = i3;
        }
        if ((i & 2048) == 0) {
            this.clickUid = null;
        } else {
            this.clickUid = str9;
        }
        if ((i & 4096) == 0) {
            this.vendor = null;
        } else {
            this.vendor = str10;
        }
        if ((i & 8192) == 0) {
            this.timeStamp = 0L;
        } else {
            this.timeStamp = j;
        }
        if ((i & c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.chatLogId = null;
        } else {
            this.chatLogId = str11;
        }
        if ((32768 & i) == 0) {
            this.logToken = null;
        } else {
            this.logToken = str12;
        }
        if ((65536 & i) == 0) {
            this.pollType = null;
        } else {
            this.pollType = str13;
        }
        if ((131072 & i) == 0) {
            this.viewableStart = 0L;
        } else {
            this.viewableStart = j2;
        }
        if ((262144 & i) == 0) {
            this.viewableEnd = 0L;
        } else {
            this.viewableEnd = j3;
        }
        if ((524288 & i) == 0) {
            this.extra = null;
        } else {
            this.extra = str14;
        }
        if ((1048576 & i) == 0) {
            this.tid = null;
        } else {
            this.tid = str15;
        }
        if ((i & 2097152) == 0) {
            this.lid = null;
        } else {
            this.lid = str16;
        }
    }

    public LogItem(String str, boolean z, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10, long j, String str11, String str12, String str13, long j2, long j3, String str14, String str15, String str16) {
        this.serviceId = str;
        this.sender = z;
        this.chatType = i;
        this.template = str2;
        this.docId = str3;
        this.subDocId = str4;
        this.tagDocId = str5;
        this.clickUrl = str6;
        this.referrer = str7;
        this.clickPos = str8;
        this.cardPos = i2;
        this.clickUid = str9;
        this.vendor = str10;
        this.timeStamp = j;
        this.chatLogId = str11;
        this.logToken = str12;
        this.pollType = str13;
        this.viewableStart = j2;
        this.viewableEnd = j3;
        this.extra = str14;
        this.tid = str15;
        this.lid = str16;
    }

    public /* synthetic */ LogItem(String str, boolean z, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10, long j, String str11, String str12, String str13, long j2, long j3, String str14, String str15, String str16, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) == 0 ? i2 : 0, (i3 & 2048) != 0 ? null : str9, (i3 & 4096) != 0 ? null : str10, (i3 & 8192) != 0 ? 0L : j, (i3 & c.DELETED_ALL_CHAT_TYPE) != 0 ? null : str11, (i3 & c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : str12, (i3 & 65536) != 0 ? null : str13, (i3 & 131072) != 0 ? 0L : j2, (i3 & 262144) == 0 ? j3 : 0L, (i3 & 524288) != 0 ? null : str14, (i3 & 1048576) != 0 ? null : str15, (i3 & 2097152) != 0 ? null : str16);
    }
}
