package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.MelonMusicListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: MelonListContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("melonlist")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b0\b\u0087\b\u0018\u0000 S2\u00020\u0001:\u0002TSBY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fBa\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b6\u00100\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b<\u00100\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010;R*\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010=\u0012\u0004\bB\u00100\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010D\u0012\u0004\bG\u00100\u001a\u0004\bE\u0010FR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010D\u0012\u0004\bJ\u00100\u001a\u0004\bI\u0010FR$\u0010M\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bK\u0010D\u0012\u0004\bL\u00100R$\u0010O\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001f\u0010D\u0012\u0004\bN\u00100R\u0019\u0010Q\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bP\u0010FR\u0019\u0010R\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bK\u0010F¨\u0006U"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "", "musicCount", "", "musicType", "buttonType", "", "Lcom/kakao/talk/bubble/leverage/model/component/MelonMusicListItem;", "musicListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Header;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Header;ILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "m", "(Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "i", "()Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "j", "()Lcom/kakao/talk/bubble/leverage/model/component/Header;", "setHeader", "(Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "getHeader$annotations", "()V", "c", "I", "k", "setMusicCount", "(I)V", "getMusicCount$annotations", "d", "Ljava/lang/String;", "getMusicType", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "f", "Ljava/util/List;", "getMusicListParam", "()Ljava/util/List;", "getMusicListParam$annotations", "g", "getButtonListParam", "getButtonListParam$annotations", "h", "getValidMusicList$annotations", "validMusicList", "getValidButtonList$annotations", "validButtonList", "l", "musicList", "buttonList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final /* data */ class MelonListContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    @JvmField
    public static final KSerializer<Object>[] k = {null, null, null, null, new f<>(MelonMusicListItem.a.a), new f<>(ButtonListItem.a.a)};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Header header;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int musicCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String musicType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer buttonType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<MelonMusicListItem> musicListParam;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List<MelonMusicListItem> validMusicList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: compiled from: MelonListContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/MelonListContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<MelonListContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public MelonListContent() {
        this((Header) null, 0, (String) null, (Integer) null, (List) null, (List) null, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void m(MelonListContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = k;
        if (output.o(serialDesc, 0) || self.header != null) {
            output.z(serialDesc, 0, Header.a.a, self.header);
        }
        if (output.o(serialDesc, 1) || self.musicCount != 0) {
            output.l(serialDesc, 1, self.musicCount);
        }
        if (output.o(serialDesc, 2) || self.musicType != null) {
            output.z(serialDesc, 2, Y0.a, self.musicType);
        }
        if (output.o(serialDesc, 3) || self.buttonType != null) {
            output.z(serialDesc, 3, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 4) || self.musicListParam != null) {
            output.z(serialDesc, 4, pVarArr[4], self.musicListParam);
        }
        if (!output.o(serialDesc, 5) && self.buttonListParam == null) {
            return;
        }
        output.z(serialDesc, 5, pVarArr[5], self.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        Header header = this.header;
        boolean zF = header != null ? header.f() : false;
        boolean z = l() != null ? !r2.isEmpty() : false;
        List<ButtonListItem> listH = h();
        return zF && z && (listH != null ? listH.isEmpty() ^ true : false);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MelonListContent)) {
            return false;
        }
        MelonListContent melonListContent = (MelonListContent) other;
        return Intrinsics.e(this.header, melonListContent.header) && this.musicCount == melonListContent.musicCount && Intrinsics.e(this.musicType, melonListContent.musicType) && Intrinsics.e(this.buttonType, melonListContent.buttonType) && Intrinsics.e(this.musicListParam, melonListContent.musicListParam) && Intrinsics.e(this.buttonListParam, melonListContent.buttonListParam);
    }

    public final List<ButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public int hashCode() {
        Header header = this.header;
        int iHashCode = (((header == null ? 0 : header.hashCode()) * 31) + Integer.hashCode(this.musicCount)) * 31;
        String str = this.musicType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.buttonType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<MelonMusicListItem> list = this.musicListParam;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ButtonListItem> list2 = this.buttonListParam;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final ButtonListItem i() {
        List<ButtonListItem> listH = h();
        if (listH != null) {
            return listH.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getMusicCount() {
        return this.musicCount;
    }

    public final List<MelonMusicListItem> l() {
        if (this.validMusicList == null) {
            this.validMusicList = C1118q.y(this.musicListParam);
        }
        return this.validMusicList;
    }

    public String toString() {
        return "MelonListContent(header=" + this.header + ", musicCount=" + this.musicCount + ", musicType=" + this.musicType + ", buttonType=" + this.buttonType + ", musicListParam=" + this.musicListParam + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public /* synthetic */ MelonListContent(int i, Header header, int i2, String str, Integer num, List list, List list2, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.header = null;
        } else {
            this.header = header;
        }
        if ((i & 2) == 0) {
            this.musicCount = 0;
        } else {
            this.musicCount = i2;
        }
        if ((i & 4) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        if ((i & 8) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        if ((i & 16) == 0) {
            this.musicListParam = null;
        } else {
            this.musicListParam = list;
        }
        if ((i & 32) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list2;
        }
        this.validMusicList = null;
        this.validButtonList = null;
    }

    public /* synthetic */ MelonListContent(Header header, int i, String str, Integer num, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : list2);
    }

    public MelonListContent(Header header, int i, String str, Integer num, List<MelonMusicListItem> list, List<ButtonListItem> list2) {
        this.header = header;
        this.musicCount = i;
        this.musicType = str;
        this.buttonType = num;
        this.musicListParam = list;
        this.buttonListParam = list2;
    }
}
