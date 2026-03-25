package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTalkMusicHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTalkMusicItem;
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

/* JADX INFO: compiled from: PlusTalkMusicContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u0000 62\u00020\u0001:\u0003\u001d76B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010$\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010$\u001a\u0004\b.\u0010/R0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010-\u0012\u0004\b4\u0010$\u001a\u0004\b1\u0010/\"\u0004\b2\u00103R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "", "musicType", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "header", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicItem;", "musicListParam", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;Ljava/util/List;)V", "", "seen0", "musicList", "validMusicList", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "Ljava/lang/String;", "getMusicType", "()Ljava/lang/String;", "setMusicType", "(Ljava/lang/String;)V", "getMusicType$annotations", "()V", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "getHeader", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;", "setHeader", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTalkMusicHeader;)V", "getHeader$annotations", "d", "Ljava/util/List;", "getMusicListParam", "()Ljava/util/List;", "getMusicListParam$annotations", "h", "setMusicList", "(Ljava/util/List;)V", "getMusicList$annotations", "f", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusTalkMusicContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String musicType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusTalkMusicHeader header;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<PlusTalkMusicItem> musicListParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<PlusTalkMusicItem> musicList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<PlusTalkMusicItem> validMusicList;

    /* JADX INFO: compiled from: PlusTalkMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusTalkMusicContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PlusTalkMusicContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent$b;", "", "", "iconResId", "<init>", "(Ljava/lang/String;II)V", "I", "getIconResId", "()I", "Companion", "a", "SONG", "ALBUM", "PLAYLIST", "DJPLAYLIST", "UNKNOWN", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.model.content.PlusTalkMusicContent$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: PlusTalkMusicContent.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent$b$a;", "", "<init>", "()V", "", "musicType", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent$b;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/plusleverage/model/content/PlusTalkMusicContent$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: compiled from: PlusTalkMusicContent.kt */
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

    static {
        PlusTalkMusicItem.a aVar = PlusTalkMusicItem.a.a;
        h = new KSerializer[]{null, null, new f<>(aVar), new f<>(aVar)};
    }

    public PlusTalkMusicContent() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    public static final /* synthetic */ void i(PlusTalkMusicContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = h;
        if (output.o(serialDesc, 0) || self.musicType != null) {
            output.z(serialDesc, 0, Y0.a, self.musicType);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, PlusTalkMusicHeader.a.a, self.header);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.h(), self.musicListParam)) {
            output.z(serialDesc, 2, pVarArr[2], self.h());
        }
        if (!output.o(serialDesc, 3) && self.validMusicList == null) {
            return;
        }
        output.z(serialDesc, 3, pVarArr[3], self.validMusicList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        String str = this.musicType;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            int i = c.a[b.INSTANCE.a(this.musicType).ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    return false;
                }
                List<PlusTalkMusicItem> listH = h();
                int size = listH != null ? listH.size() : 0;
                if (size != 0) {
                    if (size != 1) {
                        PlusTalkMusicHeader plusTalkMusicHeader = this.header;
                        return plusTalkMusicHeader != null && plusTalkMusicHeader.isValid();
                    }
                    List<PlusTalkMusicItem> listH2 = h();
                    if (listH2 != null && !listH2.isEmpty()) {
                        return true;
                    }
                }
                return false;
            }
            PlusTalkMusicHeader plusTalkMusicHeader2 = this.header;
            if (plusTalkMusicHeader2 != null && plusTalkMusicHeader2.isValid()) {
                return true;
            }
        }
        return false;
    }

    public final List<PlusTalkMusicItem> h() {
        if (this.validMusicList == null) {
            this.validMusicList = b.INSTANCE.a(this.musicType) == b.SONG ? C2534m.p(this.musicList) : this.musicList;
        }
        return this.validMusicList;
    }

    public /* synthetic */ PlusTalkMusicContent(int i, String str, PlusTalkMusicHeader plusTalkMusicHeader, List list, List list2, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.musicType = null;
        } else {
            this.musicType = str;
        }
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = plusTalkMusicHeader;
        }
        this.musicListParam = null;
        if ((i & 4) == 0) {
            this.musicList = null;
        } else {
            this.musicList = list;
        }
        if ((i & 8) == 0) {
            this.validMusicList = null;
        } else {
            this.validMusicList = list2;
        }
    }

    public /* synthetic */ PlusTalkMusicContent(String str, PlusTalkMusicHeader plusTalkMusicHeader, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : plusTalkMusicHeader, (i & 4) != 0 ? null : list);
    }

    public PlusTalkMusicContent(String str, PlusTalkMusicHeader plusTalkMusicHeader, List<PlusTalkMusicItem> list) {
        this.musicType = str;
        this.header = plusTalkMusicHeader;
        this.musicListParam = list;
        this.musicList = list;
    }
}
