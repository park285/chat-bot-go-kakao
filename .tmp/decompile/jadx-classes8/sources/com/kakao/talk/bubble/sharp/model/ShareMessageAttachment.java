package com.kakao.talk.bubble.sharp.model;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Ry0.b;
import Ry0.e;
import Ry0.w;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultFooter;
import com.kakao.talk.bubble.sharp.model.SearchResultHeader;
import com.kakao.talk.bubble.sharp.model.SearchResultTag;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.chatlog.v;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ShareMessageAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b,\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0002V#B}\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010$J\u0010\u0010'\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010.\u0012\u0004\b2\u00103\u001a\u0004\b/\u0010$\"\u0004\b0\u00101R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010.\u0012\u0004\b6\u00103\u001a\u0004\b4\u0010$\"\u0004\b5\u00101R(\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u0010.\u0012\u0004\b:\u00103\u001a\u0004\b8\u0010$\"\u0004\b9\u00101R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010.\u0012\u0004\b>\u00103\u001a\u0004\b<\u0010$\"\u0004\b=\u00101R0\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bD\u00103\u001a\u0004\b;\u0010A\"\u0004\bB\u0010CR*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u0010F\u0012\u0004\bJ\u00103\u001a\u0004\bE\u0010G\"\u0004\bH\u0010IR*\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bP\u00103\u001a\u0004\b?\u0010M\"\u0004\bN\u0010OR*\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b4\u0010L\u0012\u0004\bR\u00103\u001a\u0004\bK\u0010M\"\u0004\bQ\u0010OR0\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010@\u0012\u0004\bU\u00103\u001a\u0004\bS\u0010A\"\u0004\bT\u0010C¨\u0006W"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "Lqn/a;", "", "queryKeyword", "link", "parameter", "t", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "contentBody", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "contentHeader", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "contentFooter", "footer", "Lcom/kakao/talk/bubble/sharp/model/SearchResultTag;", "tags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcom/kakao/talk/db/model/chatlog/v$a;", "k", "()Lcom/kakao/talk/db/model/chatlog/v$a;", "a", "()Ljava/lang/String;", "b", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "setQueryKeyword", "(Ljava/lang/String;)V", "getQueryKeyword$annotations", "()V", "h", "setLink", "getLink$annotations", "c", "getParameter", "setParameter", "getParameter$annotations", "d", "getT", "setT", "getT$annotations", "e", "Ljava/util/List;", "()Ljava/util/List;", "setContentBody", "(Ljava/util/List;)V", "getContentBody$annotations", "f", "Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;", "setContentHeader", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultHeader;)V", "getContentHeader$annotations", "g", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "setContentFooter", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;)V", "getContentFooter$annotations", "setFooter", "getFooter$annotations", "j", "setTags", "getTags$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareMessageAttachment implements qn.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @JvmField
    public static final KSerializer<Object>[] k = {null, null, null, null, new f<>(SearchResultBody.a.a), null, null, null, new f<>(SearchResultTag.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String queryKeyword;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String link;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String parameter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String t;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<SearchResultBody> contentBody;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public SearchResultHeader contentHeader;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public SearchResultFooter contentFooter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public SearchResultFooter footer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public List<SearchResultTag> tags;

    /* JADX INFO: compiled from: ShareMessageAttachment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment$Companion;", "", "<init>", "()V", "", "jsonString", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "b", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit c(e eVar) {
            Intrinsics.j(eVar, "$this$Json");
            eVar.j(true);
            eVar.g(true);
            eVar.k(true);
            return Unit.a;
        }

        @JvmStatic
        public final ShareMessageAttachment b(String jsonString) {
            Intrinsics.j(jsonString, "jsonString");
            b bVarB = w.b((b) null, new Function1() { // from class: qn.b
                public final Object invoke(Object obj) {
                    return ShareMessageAttachment.Companion.c((e) obj);
                }
            }, 1, (Object) null);
            bVarB.a();
            return (ShareMessageAttachment) bVarB.c(ShareMessageAttachment.INSTANCE.serializer(), jsonString);
        }

        public final KSerializer<ShareMessageAttachment> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    public ShareMessageAttachment() {
        this((String) null, (String) null, (String) null, (String) null, (List) null, (SearchResultHeader) null, (SearchResultFooter) null, (SearchResultFooter) null, (List) null, 511, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void l(ShareMessageAttachment self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = k;
        if (output.o(serialDesc, 0) || self.queryKeyword != null) {
            output.z(serialDesc, 0, Y0.a, self.queryKeyword);
        }
        if (output.o(serialDesc, 1) || self.link != null) {
            output.z(serialDesc, 1, Y0.a, self.link);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.parameter, "")) {
            output.n(serialDesc, 2, self.parameter);
        }
        if (output.o(serialDesc, 3) || self.t != null) {
            output.z(serialDesc, 3, Y0.a, self.t);
        }
        if (output.o(serialDesc, 4) || self.contentBody != null) {
            output.z(serialDesc, 4, pVarArr[4], self.contentBody);
        }
        if (output.o(serialDesc, 5) || self.contentHeader != null) {
            output.z(serialDesc, 5, SearchResultHeader.a.a, self.contentHeader);
        }
        if (output.o(serialDesc, 6) || self.contentFooter != null) {
            output.z(serialDesc, 6, SearchResultFooter.a.a, self.contentFooter);
        }
        if (output.o(serialDesc, 7) || self.footer != null) {
            output.z(serialDesc, 7, SearchResultFooter.a.a, self.footer);
        }
        if (!output.o(serialDesc, 8) && self.tags == null) {
            return;
        }
        output.z(serialDesc, 8, pVarArr[8], self.tags);
    }

    @Override // qn.a
    /* JADX INFO: renamed from: a */
    public String getLink() {
        return this.link + this.parameter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b */
    public String getLinkCustomAndroid() {
        return null;
    }

    public final List<SearchResultBody> d() {
        return this.contentBody;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SearchResultFooter getContentFooter() {
        return this.contentFooter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareMessageAttachment)) {
            return false;
        }
        ShareMessageAttachment shareMessageAttachment = (ShareMessageAttachment) other;
        return Intrinsics.e(this.queryKeyword, shareMessageAttachment.queryKeyword) && Intrinsics.e(this.link, shareMessageAttachment.link) && Intrinsics.e(this.parameter, shareMessageAttachment.parameter) && Intrinsics.e(this.t, shareMessageAttachment.t) && Intrinsics.e(this.contentBody, shareMessageAttachment.contentBody) && Intrinsics.e(this.contentHeader, shareMessageAttachment.contentHeader) && Intrinsics.e(this.contentFooter, shareMessageAttachment.contentFooter) && Intrinsics.e(this.footer, shareMessageAttachment.footer) && Intrinsics.e(this.tags, shareMessageAttachment.tags);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchResultHeader getContentHeader() {
        return this.contentHeader;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SearchResultFooter getFooter() {
        return this.footer;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public int hashCode() {
        String str = this.queryKeyword;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.parameter.hashCode()) * 31;
        String str3 = this.t;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<SearchResultBody> list = this.contentBody;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        SearchResultHeader searchResultHeader = this.contentHeader;
        int iHashCode5 = (iHashCode4 + (searchResultHeader == null ? 0 : searchResultHeader.hashCode())) * 31;
        SearchResultFooter searchResultFooter = this.contentFooter;
        int iHashCode6 = (iHashCode5 + (searchResultFooter == null ? 0 : searchResultFooter.hashCode())) * 31;
        SearchResultFooter searchResultFooter2 = this.footer;
        int iHashCode7 = (iHashCode6 + (searchResultFooter2 == null ? 0 : searchResultFooter2.hashCode())) * 31;
        List<SearchResultTag> list2 = this.tags;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getQueryKeyword() {
        return this.queryKeyword;
    }

    public final List<SearchResultTag> j() {
        return this.tags;
    }

    public final v.a k() {
        return v.a.INSTANCE.a(this.t);
    }

    public String toString() {
        return "ShareMessageAttachment(queryKeyword=" + this.queryKeyword + ", link=" + this.link + ", parameter=" + this.parameter + ", t=" + this.t + ", contentBody=" + this.contentBody + ", contentHeader=" + this.contentHeader + ", contentFooter=" + this.contentFooter + ", footer=" + this.footer + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ ShareMessageAttachment(int i, String str, String str2, String str3, String str4, List list, SearchResultHeader searchResultHeader, SearchResultFooter searchResultFooter, SearchResultFooter searchResultFooter2, List list2, T0 t0) {
        if ((i & 1) == 0) {
            this.queryKeyword = null;
        } else {
            this.queryKeyword = str;
        }
        if ((i & 2) == 0) {
            this.link = null;
        } else {
            this.link = str2;
        }
        if ((i & 4) == 0) {
            this.parameter = "";
        } else {
            this.parameter = str3;
        }
        if ((i & 8) == 0) {
            this.t = null;
        } else {
            this.t = str4;
        }
        if ((i & 16) == 0) {
            this.contentBody = null;
        } else {
            this.contentBody = list;
        }
        if ((i & 32) == 0) {
            this.contentHeader = null;
        } else {
            this.contentHeader = searchResultHeader;
        }
        if ((i & 64) == 0) {
            this.contentFooter = null;
        } else {
            this.contentFooter = searchResultFooter;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.footer = null;
        } else {
            this.footer = searchResultFooter2;
        }
        if ((i & 256) == 0) {
            this.tags = null;
        } else {
            this.tags = list2;
        }
    }

    public ShareMessageAttachment(String str, String str2, String str3, String str4, List<SearchResultBody> list, SearchResultHeader searchResultHeader, SearchResultFooter searchResultFooter, SearchResultFooter searchResultFooter2, List<SearchResultTag> list2) {
        Intrinsics.j(str3, "parameter");
        this.queryKeyword = str;
        this.link = str2;
        this.parameter = str3;
        this.t = str4;
        this.contentBody = list;
        this.contentHeader = searchResultHeader;
        this.contentFooter = searchResultFooter;
        this.footer = searchResultFooter2;
        this.tags = list2;
    }

    public /* synthetic */ ShareMessageAttachment(String str, String str2, String str3, String str4, List list, SearchResultHeader searchResultHeader, SearchResultFooter searchResultFooter, SearchResultFooter searchResultFooter2, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : searchResultHeader, (i & 64) != 0 ? null : searchResultFooter, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : searchResultFooter2, (i & 256) != 0 ? null : list2);
    }
}
