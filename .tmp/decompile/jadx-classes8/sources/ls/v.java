package ls;

import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import cq.ChatMeta;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: ChatSharedMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0016\u001cB+\b\u0014\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0014\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rB\u0011\b\u0014\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\t\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH$¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0018\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b%\u0010&R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lls/v;", "", "Lls/v$a;", "metaType", "", "revision", "", "content", "authorId", "<init>", "(Lls/v$a;JLjava/lang/String;J)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "meta", "(Lcq/e;)V", "i", "()Lorg/json/JSONObject;", "object", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "a", "toString", "()Ljava/lang/String;", "Lls/v$a;", "d", "()Lls/v$a;", "b", "J", "e", "()J", "value", "c", "Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "g", "(J)V", "", "f", "()Z", "isMine", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class v {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a metaType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long revision;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String content;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long authorId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatSharedMeta.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lls/v$a;", "", "", "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "Companion", "a", "None", "Notice", "KakaoGroup", "Title", "Profile", "Tv", "Privilege", "TvLive", "PlustChatBackground", "DailyCard", "DailyCardProfile", "OpenLinkChannelChat", "OpenLinkBotCommand", "Warehouse", "Voiceroom", "VoiceroomCount", "Cecall", "CecallCount", "OpenLinkChatBackground", "ChatBot", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int type;
        public static final a None = new a("None", 0, 0);
        public static final a Notice = new a("Notice", 1, 1);
        public static final a KakaoGroup = new a("KakaoGroup", 2, 2);
        public static final a Title = new a("Title", 3, 3);
        public static final a Profile = new a("Profile", 4, 4);
        public static final a Tv = new a("Tv", 5, 5);
        public static final a Privilege = new a("Privilege", 6, 6);
        public static final a TvLive = new a("TvLive", 7, 7);
        public static final a PlustChatBackground = new a("PlustChatBackground", 8, 8);
        public static final a DailyCard = new a("DailyCard", 9, 9);
        public static final a DailyCardProfile = new a("DailyCardProfile", 10, 10);
        public static final a OpenLinkChannelChat = new a("OpenLinkChannelChat", 11, 13);
        public static final a OpenLinkBotCommand = new a("OpenLinkBotCommand", 12, 14);
        public static final a Warehouse = new a("Warehouse", 13, 15);
        public static final a Voiceroom = new a("Voiceroom", 14, 16);
        public static final a VoiceroomCount = new a("VoiceroomCount", 15, 17);
        public static final a Cecall = new a("Cecall", 16, 18);
        public static final a CecallCount = new a("CecallCount", 17, 19);
        public static final a OpenLinkChatBackground = new a("OpenLinkChatBackground", 18, 20);
        public static final a ChatBot = new a("ChatBot", 19, 21);

        /* JADX INFO: renamed from: ls.v$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: ChatSharedMeta.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lls/v$a$a;", "", "<init>", "()V", "", "index", "Lls/v$a;", "a", "(I)Lls/v$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(int index) {
                Object next;
                Iterator it = a.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((a) next).getType() == index) {
                        break;
                    }
                }
                a aVar = (a) next;
                return aVar == null ? a.None : aVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{None, Notice, KakaoGroup, Title, Profile, Tv, Privilege, TvLive, PlustChatBackground, DailyCard, DailyCardProfile, OpenLinkChannelChat, OpenLinkBotCommand, Warehouse, Voiceroom, VoiceroomCount, Cecall, CecallCount, OpenLinkChatBackground, ChatBot};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, int i2) {
            this.type = i2;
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

        public final int getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: ls.v$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatSharedMeta.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lls/v$b;", "", "<init>", "()V", "Lorg/json/JSONObject;", "commonObj", "Lls/v;", "b", "(Lorg/json/JSONObject;)Lls/v;", "Lcq/e;", "meta", "a", "(Lcq/e;)Lls/v;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: ls.v$b$a */
        /* JADX INFO: compiled from: ChatSharedMeta.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.Notice.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.KakaoGroup.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.Title.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.Profile.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.Privilege.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.Tv.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.TvLive.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[a.PlustChatBackground.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[a.OpenLinkChannelChat.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[a.OpenLinkBotCommand.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[a.Warehouse.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[a.Voiceroom.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[a.VoiceroomCount.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[a.Cecall.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[a.CecallCount.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[a.OpenLinkChatBackground.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[a.ChatBot.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final v a(ChatMeta meta) {
            Intrinsics.j(meta, "meta");
            try {
                switch (a.a[a.INSTANCE.a(meta.getType()).ordinal()]) {
                    case 1:
                        return new q(meta);
                    case 2:
                        return new C2935h(meta);
                    case 3:
                        return new y(meta);
                    case 4:
                        return new u(meta);
                    case 5:
                        return new t(meta);
                    case 6:
                        return new A(meta);
                    case 7:
                        return new z(meta);
                    case 8:
                        return new r(meta);
                    case 9:
                        return new C2929b(meta);
                    case 10:
                        return new H(meta);
                    case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                        return new E(meta);
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                        return new C(meta);
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                        return new B(meta);
                    case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                        return new C2932e(meta);
                    case 15:
                        return new C2931d(meta);
                    case 16:
                        return new G(meta);
                    case 17:
                        return new C2930c(meta);
                    default:
                        return null;
                }
            } catch (Exception e) {
                InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
                return null;
            }
        }

        public final v b(JSONObject commonObj) {
            Intrinsics.j(commonObj, "commonObj");
            try {
                switch (a.a[a.INSTANCE.a(commonObj.getInt("type")).ordinal()]) {
                    case 1:
                        return new q(commonObj);
                    case 2:
                        return new C2935h(commonObj);
                    case 3:
                        return new y(commonObj);
                    case 4:
                        return new u(commonObj);
                    case 5:
                        return new t(commonObj);
                    case 6:
                        return new A(commonObj);
                    case 7:
                        return new z(commonObj);
                    case 8:
                        return new r(commonObj);
                    case 9:
                        return new C2929b(commonObj);
                    case 10:
                        return new H(commonObj);
                    case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                        return new E(commonObj);
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                        return new C(commonObj);
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                        return new B(commonObj);
                    case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                        return new C2932e(commonObj);
                    case 15:
                        return new C2931d(commonObj);
                    case 16:
                        return new G(commonObj);
                    case 17:
                        return new C2930c(commonObj);
                    default:
                        return null;
                }
            } catch (Exception unused) {
                return null;
            }
        }

        public Companion() {
        }
    }

    public v(a aVar, long j, String str, long j2) {
        Intrinsics.j(aVar, "metaType");
        Intrinsics.j(str, "content");
        this.metaType = aVar;
        this.revision = j;
        this.content = str;
        this.authorId = j2;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", this.metaType.getType());
            jSONObject.put("revision", this.revision);
            jSONObject.put("content", this.content);
            return jSONObject;
        } catch (JSONException unused) {
            throw new IllegalStateException("Default properties are wrong.");
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getMetaType() {
        return this.metaType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final boolean f() {
        return C0989d.a(Kp.b.a).h(this.authorId);
    }

    public final void g(long j) {
        this.authorId = j;
    }

    public final void h(String str) {
        Intrinsics.j(str, "<set-?>");
        this.content = str;
    }

    public final JSONObject i() {
        return j(a());
    }

    public abstract JSONObject j(JSONObject object);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[metaType: " + this.metaType + "], ");
        sb.append("[revision: " + this.revision + "], ");
        sb.append("[content: " + this.content + "], ");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public /* synthetic */ v(a aVar, long j, String str, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, j, str, (i & 8) != 0 ? 0L : j2);
    }

    public v(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "commonObj");
        this.metaType = a.INSTANCE.a(jSONObject.getInt("type"));
        this.revision = jSONObject.getLong("revision");
        this.content = jSONObject.getString("content");
        this.authorId = jSONObject.has("authorId") ? jSONObject.getLong("authorId") : 0L;
    }

    public v(ChatMeta chatMeta) {
        Intrinsics.j(chatMeta, "meta");
        this.metaType = a.INSTANCE.a(chatMeta.getType());
        this.revision = chatMeta.getRevision();
        this.content = chatMeta.getContent();
        this.authorId = chatMeta.getAuthorId();
    }
}
