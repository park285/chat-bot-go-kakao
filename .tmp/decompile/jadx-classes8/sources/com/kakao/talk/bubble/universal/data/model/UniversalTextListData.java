package com.kakao.talk.bubble.universal.data.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.f;

/* JADX INFO: compiled from: UniversalTextListData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u001f-B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b%\u0010#\u001a\u0004\b\u001f\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010&\u0012\u0004\b(\u0010#\u001a\u0004\b$\u0010'R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010)\u0012\u0004\b,\u0010#\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData;", "", "", "title", "desc", "", "linkify", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "getTitle$annotations", "()V", "b", "getDesc$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getLinkify$annotations", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "getLink", "()Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "getLink$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalTextListData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String desc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean linkify;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final UniversalLinkData link;

    /* JADX INFO: compiled from: UniversalTextListData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalTextListData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalTextListData() {
        this((String) null, (String) null, (Boolean) null, (UniversalLinkData) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(UniversalTextListData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.title != null) {
            output.z(serialDesc, 0, Y0.a, self.title);
        }
        if (output.o(serialDesc, 1) || self.desc != null) {
            output.z(serialDesc, 1, Y0.a, self.desc);
        }
        if (output.o(serialDesc, 2) || self.linkify != null) {
            output.z(serialDesc, 2, f.e, self.linkify);
        }
        if (!output.o(serialDesc, 3) && self.link == null) {
            return;
        }
        output.z(serialDesc, 3, xn.o.c, self.link);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getLinkify() {
        return this.linkify;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalTextListData)) {
            return false;
        }
        UniversalTextListData universalTextListData = (UniversalTextListData) other;
        return Intrinsics.e(this.title, universalTextListData.title) && Intrinsics.e(this.desc, universalTextListData.desc) && Intrinsics.e(this.linkify, universalTextListData.linkify) && Intrinsics.e(this.link, universalTextListData.link);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.linkify;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        UniversalLinkData universalLinkData = this.link;
        return iHashCode3 + (universalLinkData != null ? universalLinkData.hashCode() : 0);
    }

    public String toString() {
        return "UniversalTextListData(title=" + this.title + ", desc=" + this.desc + ", linkify=" + this.linkify + ", link=" + this.link + ")";
    }

    public /* synthetic */ UniversalTextListData(int i, String str, String str2, Boolean bool, UniversalLinkData universalLinkData, T0 t0) {
        if ((i & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.desc = null;
        } else {
            this.desc = str2;
        }
        if ((i & 4) == 0) {
            this.linkify = null;
        } else {
            this.linkify = bool;
        }
        if ((i & 8) == 0) {
            this.link = null;
        } else {
            this.link = universalLinkData;
        }
    }

    public UniversalTextListData(String str, String str2, Boolean bool, UniversalLinkData universalLinkData) {
        this.title = str;
        this.desc = str2;
        this.linkify = bool;
        this.link = universalLinkData;
    }

    public /* synthetic */ UniversalTextListData(String str, String str2, Boolean bool, UniversalLinkData universalLinkData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : universalLinkData);
    }
}
