package ry0;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: gs.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LinkMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lgs/e;", "", "<init>", "()V", "Lorg/json/JSONObject;", "rawJson", "", "a", "(Lorg/json/JSONObject;)V", "", "", "b", "Ljava/util/Map;", "symbolMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2544e {
    public static final C2544e a = new C2544e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, String> symbolMap = new HashMap();
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: gs.e$a */
    /* JADX INFO: compiled from: LinkMapper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$¨\u0006%"}, d2 = {"Lgs/e$a;", "", "", "rawSymbol", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "get", "()Ljava/lang/String;", "Ljava/lang/String;", "forwardable", "linkver", "apiver", "appname", "appkey", "appid", "appver", "objs", "kakaoverified", "extras", "vtype", "msg", "to", "src", "width", "height", "action", "action_actionInfo", "action_type", "action_url", "action_dlgMsg", "action_auth", "action_ext_type", "playweb", "sound", "autoplay", "subs", "msg_type", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String rawSymbol;
        public static final a forwardable = new a("forwardable", 0, "f");
        public static final a linkver = new a("linkver", 1, "lv");
        public static final a apiver = new a("apiver", 2, "v");
        public static final a appname = new a("appname", 3, "an");
        public static final a appkey = new a("appkey", 4, "ak");
        public static final a appid = new a("appid", 5, "ai");
        public static final a appver = new a("appver", 6, "av");
        public static final a objs = new a("objs", 7, "os");
        public static final a kakaoverified = new a("kakaoverified", 8, "kv");
        public static final a extras = new a("extras", 9, "extras");
        public static final a vtype = new a("vtype", 10, "t");
        public static final a msg = new a("msg", 11, "m");
        public static final a to = new a("to", 12, "r");
        public static final a src = new a("src", 13, "u");
        public static final a width = new a("width", 14, "w");
        public static final a height = new a("height", 15, "h");
        public static final a action = new a("action", 16, "a");
        public static final a action_actionInfo = new a("action_actionInfo", 17, "ai");
        public static final a action_type = new a("action_type", 18, "at");
        public static final a action_url = new a("action_url", 19, "au");
        public static final a action_dlgMsg = new a("action_dlgMsg", 20, "am");
        public static final a action_auth = new a("action_auth", 21, "aa");
        public static final a action_ext_type = new a("action_ext_type", 22, "xat");
        public static final a playweb = new a("playweb", 23, "pu");
        public static final a sound = new a("sound", 24, "su");
        public static final a autoplay = new a("autoplay", 25, "ap");
        public static final a subs = new a("subs", 26, "sos");
        public static final a msg_type = new a("msg_type", 27, "lt");

        private static final /* synthetic */ a[] $values() {
            return new a[]{forwardable, linkver, apiver, appname, appkey, appid, appver, objs, kakaoverified, extras, vtype, msg, to, src, width, height, action, action_actionInfo, action_type, action_url, action_dlgMsg, action_auth, action_ext_type, playweb, sound, autoplay, subs, msg_type};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i, String str2) {
            this.rawSymbol = str2;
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

        /* JADX INFO: renamed from: get, reason: from getter */
        public final String getRawSymbol() {
            return this.rawSymbol;
        }
    }

    public final void a(JSONObject rawJson) {
        Intrinsics.j(rawJson, "rawJson");
    }
}
