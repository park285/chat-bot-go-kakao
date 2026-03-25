package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import iy0.s;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: MelonMusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("melonmusic")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0003&GFBA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010-\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u00105\u0012\u0004\b9\u0010-\u001a\u0004\b6\u0010\u001c\"\u0004\b7\u00108R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010:\u0012\u0004\b>\u0010-\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010=R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bE\u0010-\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006H"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "", "isAdult", "", "musicType", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;ZLjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Lcom/kakao/talk/bubble/leverage/model/component/TextItem;ZLjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Z", "d", "()Ljava/lang/String;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "j", "()Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "setThumbnail", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;)V", "getThumbnail$annotations", "()V", "c", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "i", "()Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "getTextItem$annotations", "Z", "k", "setAdult", "(Z)V", "isAdult$annotations", "Ljava/lang/String;", "h", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "f", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "g", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MelonMusicContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Thumbnail thumbnail;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public boolean isAdult;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String musicType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: compiled from: MelonMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<MelonMusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MelonMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent$b;", "", "", "iconResId", "<init>", "(Ljava/lang/String;II)V", "I", "getIconResId", "()I", "Companion", "a", "SONG", "ALBUM", "PLAYLIST", "DJPLAYLIST", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int iconResId;
        public static final b SONG = new b("SONG", 0, 2131231749);
        public static final b ALBUM = new b("ALBUM", 1, 2131231745);
        public static final b PLAYLIST = new b("PLAYLIST", 2, 2131231749);
        public static final b DJPLAYLIST = new b("DJPLAYLIST", 3, 2131231749);

        /* JADX INFO: renamed from: com.kakao.talk.bubble.leverage.model.content.MelonMusicContent$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MelonMusicContent.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent$b$a;", "", "<init>", "()V", "", "musicType", "Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent$b;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/leverage/model/content/MelonMusicContent$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            public final b a(String musicType) {
                b bVar;
                b[] bVarArrValues = b.values();
                int length = bVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        bVar = null;
                        break;
                    }
                    bVar = bVarArrValues[i];
                    if (s.J(bVar.name(), musicType, true)) {
                        break;
                    }
                    i++;
                }
                return bVar == null ? b.SONG : bVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{SONG, ALBUM, PLAYLIST, DJPLAYLIST};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i, int i2) {
            this.iconResId = i2;
        }

        @JvmStatic
        public static final b convert(String str) {
            return INSTANCE.a(str);
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int getIconResId() {
            return this.iconResId;
        }
    }

    public MelonMusicContent() {
        this((Thumbnail) null, (TextItem) null, false, (String) null, (Link) null, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void l(MelonMusicContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        if (output.o(serialDesc, 0) || self.thumbnail != null) {
            output.z(serialDesc, 0, Thumbnail.a.a, self.thumbnail);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.isAdult) {
            output.m(serialDesc, 2, self.isAdult);
        }
        if (output.o(serialDesc, 3) || self.musicType != null) {
            output.z(serialDesc, 3, Y0.a, self.musicType);
        }
        if (!output.o(serialDesc, 4) && self.link == null) {
            return;
        }
        output.z(serialDesc, 4, Link.a.a, self.link);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public String d() {
        TextItem textItem = this.textItem;
        if (textItem == null || !textItem.isValid()) {
            return null;
        }
        String strD = textItem.d();
        String strD2 = (strD == null || StringsKt__StringsKt.z0(strD)) ? "" : textItem.d();
        String strA = textItem.a();
        if (strA == null || StringsKt__StringsKt.z0(strA)) {
            return strD2;
        }
        if (strD2 != null && !StringsKt__StringsKt.z0(strD2)) {
            strD2 = strD2 + "\n\n";
        }
        return strD2 + textItem.a();
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        TitleDesc titleDesc;
        TextItem textItem = this.textItem;
        if (textItem == null || (titleDesc = textItem.getTitleDesc()) == null) {
            return false;
        }
        return titleDesc.f();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MelonMusicContent)) {
            return false;
        }
        MelonMusicContent melonMusicContent = (MelonMusicContent) other;
        return Intrinsics.e(this.thumbnail, melonMusicContent.thumbnail) && Intrinsics.e(this.textItem, melonMusicContent.textItem) && this.isAdult == melonMusicContent.isAdult && Intrinsics.e(this.musicType, melonMusicContent.musicType) && Intrinsics.e(this.link, melonMusicContent.link);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMusicType() {
        return this.musicType;
    }

    public int hashCode() {
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode = (thumbnail == null ? 0 : thumbnail.hashCode()) * 31;
        TextItem textItem = this.textItem;
        int iHashCode2 = (((iHashCode + (textItem == null ? 0 : textItem.hashCode())) * 31) + Boolean.hashCode(this.isAdult)) * 31;
        String str = this.musicType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Link link = this.link;
        return iHashCode3 + (link != null ? link.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsAdult() {
        return this.isAdult;
    }

    public String toString() {
        return "MelonMusicContent(thumbnail=" + this.thumbnail + ", textItem=" + this.textItem + ", isAdult=" + this.isAdult + ", musicType=" + this.musicType + ", link=" + this.link + ")";
    }

    public /* synthetic */ MelonMusicContent(int i, Thumbnail thumbnail, TextItem textItem, boolean z, String str, Link link, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.thumbnail = null;
        } else {
            this.thumbnail = thumbnail;
        }
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i & 4) == 0) {
            this.isAdult = false;
        } else {
            this.isAdult = z;
        }
        if ((i & 8) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        if ((i & 16) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
    }

    public /* synthetic */ MelonMusicContent(Thumbnail thumbnail, TextItem textItem, boolean z, String str, Link link, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : thumbnail, (i & 2) != 0 ? null : textItem, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : link);
    }

    public MelonMusicContent(Thumbnail thumbnail, TextItem textItem, boolean z, String str, Link link) {
        this.thumbnail = thumbnail;
        this.textItem = textItem;
        this.isAdult = z;
        this.musicType = str;
        this.link = link;
    }
}
