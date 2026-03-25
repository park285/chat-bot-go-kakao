package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusKakaoLinkInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 12\u00020\u0001:\u0002\u00151BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u0017\u0012\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010\u0017\u0012\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010\u0017\u0012\u0004\b)\u0010\u001d\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u001d\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;", "", "", "linkver", "appkey", "appver", "appid", "", "template_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Ljava/lang/String;", "getLinkver", "()Ljava/lang/String;", "setLinkver", "(Ljava/lang/String;)V", "getLinkver$annotations", "()V", "b", "getAppkey", "setAppkey", "getAppkey$annotations", "c", "getAppver", "setAppver", "getAppver$annotations", "d", "getAppid", "setAppid", "getAppid$annotations", "e", "I", "getTemplate_id", "()I", "setTemplate_id", "(I)V", "getTemplate_id$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusKakaoLinkInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String linkver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String appkey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String appver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String appid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int template_id;

    /* JADX INFO: compiled from: PlusKakaoLinkInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusKakaoLinkInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusKakaoLinkInfo() {
        this((String) null, (String) null, (String) null, (String) null, 0, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void a(PlusKakaoLinkInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.linkver != null) {
            output.z(serialDesc, 0, Y0.a, self.linkver);
        }
        if (output.o(serialDesc, 1) || self.appkey != null) {
            output.z(serialDesc, 1, Y0.a, self.appkey);
        }
        if (output.o(serialDesc, 2) || self.appver != null) {
            output.z(serialDesc, 2, Y0.a, self.appver);
        }
        if (output.o(serialDesc, 3) || self.appid != null) {
            output.z(serialDesc, 3, Y0.a, self.appid);
        }
        if (!output.o(serialDesc, 4) && self.template_id == 0) {
            return;
        }
        output.l(serialDesc, 4, self.template_id);
    }

    public /* synthetic */ PlusKakaoLinkInfo(int i, String str, String str2, String str3, String str4, int i2, T0 t0) {
        if ((i & 1) == 0) {
            this.linkver = null;
        } else {
            this.linkver = str;
        }
        if ((i & 2) == 0) {
            this.appkey = null;
        } else {
            this.appkey = str2;
        }
        if ((i & 4) == 0) {
            this.appver = null;
        } else {
            this.appver = str3;
        }
        if ((i & 8) == 0) {
            this.appid = null;
        } else {
            this.appid = str4;
        }
        if ((i & 16) == 0) {
            this.template_id = 0;
        } else {
            this.template_id = i2;
        }
    }

    public PlusKakaoLinkInfo(String str, String str2, String str3, String str4, int i) {
        this.linkver = str;
        this.appkey = str2;
        this.appver = str3;
        this.appid = str4;
        this.template_id = i;
    }

    public /* synthetic */ PlusKakaoLinkInfo(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }
}
