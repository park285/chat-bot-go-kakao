package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.TalkMusicHeader;
import com.kakao.talk.bubble.leverage.model.component.TalkMusicItem;
import iy0.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: TalkMusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("talkmusic")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0003#;:B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010)\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010'R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010)\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010)\u001a\u0004\b3\u00104R$\u00107\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u00102\u0012\u0004\b6\u0010)R\u0019\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b8\u00104¨\u0006<"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "", "musicType", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "header", "", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicItem;", "musicListParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "j", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "()V", "c", "Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "h", "()Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;", "setHeader", "(Lcom/kakao/talk/bubble/leverage/model/component/TalkMusicHeader;)V", "getHeader$annotations", "d", "Ljava/util/List;", "getMusicListParam", "()Ljava/util/List;", "getMusicListParam$annotations", "getValidMusicList$annotations", "validMusicList", "i", "musicList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TalkMusicContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    @JvmField
    public static final KSerializer<Object>[] g = {null, null, new f<>(TalkMusicItem.a.a)};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String musicType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public TalkMusicHeader header;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<TalkMusicItem> musicListParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<TalkMusicItem> validMusicList;

    /* JADX INFO: compiled from: TalkMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TalkMusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TalkMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent$b;", "", "", "iconResId", "<init>", "(Ljava/lang/String;II)V", "I", "getIconResId", "()I", "Companion", "a", "SONG", "ALBUM", "PLAYLIST", "DJPLAYLIST", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int iconResId;
        public static final b SONG = new b("SONG", 0, 2131231758);
        public static final b ALBUM = new b("ALBUM", 1, 2131231755);
        public static final b PLAYLIST = new b("PLAYLIST", 2, 2131231756);
        public static final b DJPLAYLIST = new b("DJPLAYLIST", 3, 2131231756);
        public static final b UNKNOWN = new b("UNKNOWN", 4, 0);

        /* JADX INFO: renamed from: com.kakao.talk.bubble.leverage.model.content.TalkMusicContent$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TalkMusicContent.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent$b$a;", "", "<init>", "()V", "", "musicType", "Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent$b;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/leverage/model/content/TalkMusicContent$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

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
                return bVar == null ? b.UNKNOWN : bVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{SONG, ALBUM, PLAYLIST, DJPLAYLIST, UNKNOWN};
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

    /* JADX INFO: compiled from: TalkMusicContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.DJPLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.SONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public TalkMusicContent() {
        this((String) null, (TalkMusicHeader) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(TalkMusicContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = g;
        if (output.o(serialDesc, 0) || self.musicType != null) {
            output.z(serialDesc, 0, Y0.a, self.musicType);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, TalkMusicHeader.a.a, self.header);
        }
        if (!output.o(serialDesc, 2) && self.musicListParam == null) {
            return;
        }
        output.z(serialDesc, 2, pVarArr[2], self.musicListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        String str = this.musicType;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            int i = c.a[b.INSTANCE.a(this.musicType).ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    return false;
                }
                List<TalkMusicItem> listI = i();
                int size = listI != null ? listI.size() : 0;
                if (size != 0) {
                    if (size != 1) {
                        TalkMusicHeader talkMusicHeader = this.header;
                        return talkMusicHeader != null && talkMusicHeader.isValid();
                    }
                    List<TalkMusicItem> listI2 = i();
                    if (listI2 != null && !listI2.isEmpty()) {
                        return true;
                    }
                }
                return false;
            }
            TalkMusicHeader talkMusicHeader2 = this.header;
            if (talkMusicHeader2 != null && talkMusicHeader2.isValid()) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TalkMusicContent)) {
            return false;
        }
        TalkMusicContent talkMusicContent = (TalkMusicContent) other;
        return Intrinsics.e(this.musicType, talkMusicContent.musicType) && Intrinsics.e(this.header, talkMusicContent.header) && Intrinsics.e(this.musicListParam, talkMusicContent.musicListParam);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TalkMusicHeader getHeader() {
        return this.header;
    }

    public int hashCode() {
        String str = this.musicType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TalkMusicHeader talkMusicHeader = this.header;
        int iHashCode2 = (iHashCode + (talkMusicHeader == null ? 0 : talkMusicHeader.hashCode())) * 31;
        List<TalkMusicItem> list = this.musicListParam;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final List<TalkMusicItem> i() {
        if (this.validMusicList == null) {
            this.validMusicList = b.INSTANCE.a(this.musicType) == b.SONG ? C1118q.y(this.musicListParam) : this.musicListParam;
        }
        return this.validMusicList;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMusicType() {
        return this.musicType;
    }

    public String toString() {
        return "TalkMusicContent(musicType=" + this.musicType + ", header=" + this.header + ", musicListParam=" + this.musicListParam + ")";
    }

    public /* synthetic */ TalkMusicContent(int i, String str, TalkMusicHeader talkMusicHeader, List list, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = talkMusicHeader;
        }
        if ((i & 4) == 0) {
            this.musicListParam = null;
        } else {
            this.musicListParam = list;
        }
        this.validMusicList = null;
    }

    public /* synthetic */ TalkMusicContent(String str, TalkMusicHeader talkMusicHeader, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : talkMusicHeader, (i & 4) != 0 ? null : list);
    }

    public TalkMusicContent(String str, TalkMusicHeader talkMusicHeader, List<TalkMusicItem> list) {
        this.musicType = str;
        this.header = talkMusicHeader;
        this.musicListParam = list;
    }
}
