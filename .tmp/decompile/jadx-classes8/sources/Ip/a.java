package Ip;

import L00.T1;
import OK.a;
import android.text.Html;
import com.kakao.talk.application.App;
import com.kakao.talk.db.model.Friend;
import cq.ChatLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C2730t;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FeedType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b&\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0004\u0013\u0014\u0015\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1¨\u00062"}, d2 = {"LIp/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "Lhp/t;", "chatRoom", "Lorg/json/JSONObject;", "jsonMessage", "", "hideProfile", "", "generateMessage", "(Lhp/t;Lorg/json/JSONObject;Z)Ljava/lang/CharSequence;", "I", "getValue", "()I", "Companion", "C", "d", "n", "e", "UNDEFINED", "LOCAL_LEAVE", "INVITE", "LEAVE", "SECRET_LEAVE", "OPENLINK_JOIN", "OPENLINK_DELETE_LINK", "OPENLINK_KICKED", "CHAT_KICKED", "CHAT_DELETED", "RICH_CONTENT", "STAFF_ON", "STAFF_OFF", "OPENLINK_REWRITE_FEED", "DELETE_TO_ALL", "OPENLINK_HAND_OVER_HOST", "DRAWER_DELETED", "WAREHOUSE_EVENT", "OPENLINK_ILLEGAL_BLIND", "TIMECHAT_SAFE_BOT_BLIND", "OPENLINK_BLIND", "CHAT_BOT_EVENT", "FEED_TYPE_SET_MSGTTL", "MODIFY_MESSAGE", "OPENCHAT_REWRITES_FEED", "MANAGER_SPEAK_MODE", "LINKIFY_GIFT_FEED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final a UNDEFINED = new a("UNDEFINED", 0, -999999);
    public static final a LOCAL_LEAVE = new a("LOCAL_LEAVE", 1) { // from class: Ip.a.l
        {
            int i2 = -1;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.u(chatRoom);
        }
    };
    public static final a INVITE = new a("INVITE", 2) { // from class: Ip.a.i
        {
            int i2 = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            boolean zOptBoolean = jsonMessage.optBoolean("byLink", false);
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("inviter");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            JSONArray jSONArray = jsonMessage.getJSONArray("members");
            Intrinsics.i(jSONArray, "getJSONArray(...)");
            List<OK.a> listB = aVar.b(jSONArray);
            boolean z2 = false;
            ArrayList arrayList = new ArrayList(listB.size());
            for (OK.a aVar2 : listB) {
                if (aVar2.c() == C0989d.a(Kp.b.a).getUserId()) {
                    z2 = true;
                } else {
                    arrayList.add(O3.q(chatRoom) ? ls.l.B(chatRoom.U0(), aVar2.c(), chatRoom.getLinkId(), null, 4, null) : ls.l.s(chatRoom.U0(), aVar2.c(), null, 2, null));
                }
            }
            if (aVarA.c() == C0989d.a(Kp.b.a).getUserId()) {
                return arrayList.size() > 1 ? T1.x(arrayList, chatRoom, hideProfile, zOptBoolean) : T1.x(arrayList, chatRoom, hideProfile, zOptBoolean);
            }
            Friend friendB = O3.q(chatRoom) ? ls.l.B(chatRoom.U0(), aVarA.c(), chatRoom.getLinkId(), null, 4, null) : ls.l.s(chatRoom.U0(), aVarA.c(), null, 2, null);
            String string = (friendB.E0() || aVarA.a() == 9) ? App.I.a().getResources().getString(2132026088) : friendB.getType() == Qr.w.NotComplete ? aVarA.b() : friendB.b();
            Intrinsics.g(string);
            return T1.F(friendB, string, arrayList, z2, chatRoom, hideProfile, zOptBoolean);
        }
    };
    public static final a LEAVE = new a("LEAVE", 3) { // from class: Ip.a.j
        {
            int i2 = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("member");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            Friend friendA = O3.q(chatRoom) ? chatRoom.U0().A(aVarA.c(), chatRoom.getLinkId(), aVarA) : chatRoom.U0().r(aVarA.c(), aVarA);
            boolean zOptBoolean = jsonMessage.optBoolean("kicked", false);
            boolean zOptBoolean2 = jsonMessage.optBoolean("memorial", false);
            String string = (friendA.E0() || aVarA.a() == 9) ? App.I.a().getResources().getString(2132026088) : friendA.getType() == Qr.w.NotComplete ? aVarA.b() : friendA.b();
            Intrinsics.g(string);
            return T1.s(string, friendA, chatRoom, hideProfile, zOptBoolean, zOptBoolean2);
        }
    };
    public static final a SECRET_LEAVE = new a("SECRET_LEAVE", 4) { // from class: Ip.a.x
        {
            int i2 = 3;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            String string;
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONArray jSONArray = jsonMessage.getJSONArray("members");
            Intrinsics.i(jSONArray, "getJSONArray(...)");
            List<OK.a> listB = aVar.b(jSONArray);
            HashMap map = new HashMap();
            boolean zOptBoolean = jsonMessage.optBoolean("memorial", false);
            for (OK.a aVar2 : listB) {
                if (C0989d.a(Kp.b.a).h(aVar2.c())) {
                    string = com.kakao.talk.myprofile.data.a.a.g().getNickName();
                } else {
                    Friend friendR = chatRoom.U0().r(aVar2.c(), aVar2);
                    string = aVar2.a() == 9 ? App.I.a().getResources().getString(2132026088) : friendR.getType() == Qr.w.NotComplete ? aVar2.b() : friendR.b();
                    Intrinsics.g(string);
                }
                map.put(Long.valueOf(aVar2.c()), string);
            }
            return T1.H(map, chatRoom, jsonMessage.optBoolean("e", false), zOptBoolean);
        }
    };
    public static final a OPENLINK_JOIN = new a("OPENLINK_JOIN", 5) { // from class: Ip.a.t
        {
            int i2 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.B(chatRoom, jsonMessage, hideProfile);
        }
    };
    public static final a OPENLINK_DELETE_LINK = new a("OPENLINK_DELETE_LINK", 6) { // from class: Ip.a.q
        {
            int i2 = 5;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.y(chatRoom);
        }
    };
    public static final a OPENLINK_KICKED = new a("OPENLINK_KICKED", 7) { // from class: Ip.a.u
        {
            int i2 = 6;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("member");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            return aVarA.c() == C0989d.a(Kp.b.a).getUserId() ? T1.D(chatRoom) : T1.C(aVarA, chatRoom, hideProfile);
        }
    };
    public static final a CHAT_KICKED = new a("CHAT_KICKED", 8) { // from class: Ip.a.c
        {
            int i2 = 7;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("member");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            return aVarA.c() == C0989d.a(Kp.b.a).getUserId() ? T1.p() : T1.C(aVarA, chatRoom, hideProfile);
        }
    };
    public static final a CHAT_DELETED = new a("CHAT_DELETED", 9) { // from class: Ip.a.b
        {
            int i2 = 8;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.p();
        }
    };
    public static final a RICH_CONTENT = new a("RICH_CONTENT", 10) { // from class: Ip.a.w
        {
            int i2 = 10;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return Html.fromHtml(jsonMessage.getString("text"));
        }
    };
    public static final a STAFF_ON = new a("STAFF_ON", 11) { // from class: Ip.a.z
        {
            int i2 = 11;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("member");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            return T1.I(true, O3.q(chatRoom) ? chatRoom.U0().A(aVarA.c(), chatRoom.getLinkId(), aVarA).b() : chatRoom.U0().r(aVarA.c(), aVarA).b(), hideProfile);
        }
    };
    public static final a STAFF_OFF = new a("STAFF_OFF", 12) { // from class: Ip.a.y
        {
            int i2 = 12;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("member");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            return T1.I(false, O3.q(chatRoom) ? chatRoom.U0().A(aVarA.c(), chatRoom.getLinkId(), aVarA).b() : chatRoom.U0().r(aVarA.c(), aVarA).b(), hideProfile);
        }
    };
    public static final a OPENLINK_REWRITE_FEED = new a("OPENLINK_REWRITE_FEED", 13) { // from class: Ip.a.v
        {
            int i2 = 13;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.E();
        }
    };
    public static final a DELETE_TO_ALL = new a("DELETE_TO_ALL", 14) { // from class: Ip.a.f
        {
            int i2 = 14;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.o();
        }
    };
    public static final a OPENLINK_HAND_OVER_HOST = new a("OPENLINK_HAND_OVER_HOST", 15) { // from class: Ip.a.r
        {
            int i2 = 15;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            a.a aVar = OK.a.d;
            JSONObject jSONObject = jsonMessage.getJSONObject("newHost");
            Intrinsics.i(jSONObject, "getJSONObject(...)");
            OK.a aVarA = aVar.a(jSONObject);
            JSONObject jSONObject2 = jsonMessage.getJSONObject("prevHost");
            Intrinsics.i(jSONObject2, "getJSONObject(...)");
            OK.a aVarA2 = aVar.a(jSONObject2);
            return C0989d.a(Kp.b.a).h(aVarA.c()) ? T1.A(chatRoom, aVarA, aVarA2, hideProfile) : T1.z(chatRoom, aVarA, aVarA2, hideProfile);
        }
    };
    public static final a DRAWER_DELETED = new a("DRAWER_DELETED", 16) { // from class: Ip.a.g
        {
            int i2 = 16;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.o();
        }
    };
    public static final a WAREHOUSE_EVENT = new a("WAREHOUSE_EVENT", 17) { // from class: Ip.a.B
        {
            int i2 = 18;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.J(chatRoom, jsonMessage, hideProfile);
        }
    };
    public static final a OPENLINK_ILLEGAL_BLIND = new a("OPENLINK_ILLEGAL_BLIND", 18) { // from class: Ip.a.s
        {
            int i2 = 19;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.L(jsonMessage);
        }
    };
    public static final a TIMECHAT_SAFE_BOT_BLIND = new a("TIMECHAT_SAFE_BOT_BLIND", 19) { // from class: Ip.a.A
        {
            int i2 = 21;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.G();
        }
    };
    public static final a OPENLINK_BLIND = new a("OPENLINK_BLIND", 20) { // from class: Ip.a.p
        {
            int i2 = 22;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.N(jsonMessage);
        }
    };
    public static final a CHAT_BOT_EVENT = new a("CHAT_BOT_EVENT", 21) { // from class: Ip.a.a
        {
            int i2 = 23;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            return T1.a.n(chatRoom, jsonMessage, hideProfile);
        }
    };
    public static final a FEED_TYPE_SET_MSGTTL = new a("FEED_TYPE_SET_MSGTTL", 22) { // from class: Ip.a.h
        {
            int i2 = 24;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.l(jsonMessage.optInt("msgTtl", 0));
        }
    };
    public static final a MODIFY_MESSAGE = new a("MODIFY_MESSAGE", 23, 25);
    public static final a OPENCHAT_REWRITES_FEED = new a("OPENCHAT_REWRITES_FEED", 24) { // from class: Ip.a.o
        {
            int i2 = 26;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.N(jsonMessage);
        }
    };
    public static final a MANAGER_SPEAK_MODE = new a("MANAGER_SPEAK_MODE", 25) { // from class: Ip.a.m
        {
            int i2 = 27;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            return T1.a.v(jsonMessage);
        }
    };
    public static final a LINKIFY_GIFT_FEED = new a("LINKIFY_GIFT_FEED", 26) { // from class: Ip.a.k
        {
            int i2 = 28;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // Ip.a
        public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
            Intrinsics.j(chatRoom, "chatRoom");
            if (jsonMessage == null) {
                return null;
            }
            Friend friendS = ls.l.s(chatRoom.U0(), jsonMessage.getLong("eventUserId"), null, 2, null);
            String string = friendS.E0() ? App.I.a().getResources().getString(2132026088) : friendS.b();
            Intrinsics.g(string);
            return T1.a.t(string, hideProfile, C2844b.p(chatRoom.y1()));
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FeedType.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"LIp/a$C;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "CREATE", "CHANGE_NAME", "MEDIA_BACKUP_STOP", "MEDIA_BACKUP_RESUME", "SUSPEND", "RESUME", "DESTROY", "UNDEFINED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ C[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int value;
        public static final C CREATE = new C("CREATE", 0, 1);
        public static final C CHANGE_NAME = new C("CHANGE_NAME", 1, 2);
        public static final C MEDIA_BACKUP_STOP = new C("MEDIA_BACKUP_STOP", 2, 3);
        public static final C MEDIA_BACKUP_RESUME = new C("MEDIA_BACKUP_RESUME", 3, 4);
        public static final C SUSPEND = new C("SUSPEND", 4, 5);
        public static final C RESUME = new C("RESUME", 5, 6);
        public static final C DESTROY = new C("DESTROY", 6, 7);
        public static final C UNDEFINED = new C("UNDEFINED", 7, -123456);

        /* JADX INFO: renamed from: Ip.a$C$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: FeedType.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIp/a$C$a;", "", "<init>", "()V", "", "i", "LIp/a$C;", "a", "(I)LIp/a$C;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final C a(int i) {
                for (C c : C.values()) {
                    if (c.getValue() == i) {
                        return c;
                    }
                }
                return C.UNDEFINED;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ C[] $values() {
            return new C[]{CREATE, CHANGE_NAME, MEDIA_BACKUP_STOP, MEDIA_BACKUP_RESUME, SUSPEND, RESUME, DESTROY, UNDEFINED};
        }

        static {
            C[] cArr$values = $values();
            $VALUES = cArr$values;
            $ENTRIES = EnumEntriesKt.a(cArr$values);
            INSTANCE = new Companion(null);
        }

        private C(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<C> getEntries() {
            return $ENTRIES;
        }

        public static C valueOf(String str) {
            return (C) Enum.valueOf(C.class, str);
        }

        public static C[] values() {
            return (C[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FeedType.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"LIp/a$d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "UNDEFINED", "INVITE", "LEAVE", "BANNED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int value;
        public static final d UNDEFINED = new d("UNDEFINED", 0, -123456);
        public static final d INVITE = new d("INVITE", 1, 1);
        public static final d LEAVE = new d("LEAVE", 2, 2);
        public static final d BANNED = new d("BANNED", 3, 3);

        /* JADX INFO: renamed from: Ip.a$d$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: FeedType.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIp/a$d$a;", "", "<init>", "()V", "", "i", "LIp/a$d;", "a", "(I)LIp/a$d;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a(int i) {
                Object next;
                Iterator it = d.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((d) next).getValue() == i) {
                        break;
                    }
                }
                d dVar = (d) next;
                return dVar == null ? d.UNDEFINED : dVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ d[] $values() {
            return new d[]{UNDEFINED, INVITE, LEAVE, BANNED};
        }

        static {
            d[] dVarArr$values = $values();
            $VALUES = dVarArr$values;
            $ENTRIES = EnumEntriesKt.a(dVarArr$values);
            INSTANCE = new Companion(null);
        }

        private d(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: Ip.a$e, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FeedType.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b$\u0010\u001bJ\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001bJ\u0015\u0010*\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u001bJ\u0017\u0010,\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b.\u0010(¨\u0006/"}, d2 = {"LIp/a$e;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "b", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;)Ljava/lang/CharSequence;", "", "chatLogMessage", "", "hideProfile", "c", "(Lhp/t;Ljava/lang/String;Z)Ljava/lang/CharSequence;", "message", "LIp/a;", "d", "(Ljava/lang/String;)LIp/a;", "feedType", "h", "(LIp/a;)Z", "j", "k", "f", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "attachment", "", "id", "o", "(Ljava/lang/String;J)Z", "Lcq/d;", "n", "(Lcq/d;)Z", "g", "e", "p", "q", "(Ljava/lang/String;)Z", "l", "i", "", "a", "(I)LIp/a;", "m", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final a a(int i) {
            for (a aVar : a.values()) {
                if (aVar.getValue() == i) {
                    return aVar;
                }
            }
            return a.UNDEFINED;
        }

        @JvmStatic
        public final CharSequence b(C2730t chatRoom, com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (chatRoom == null) {
                return null;
            }
            try {
                a aVarD = d(chatLog.h1());
                return aVarD == a.RICH_CONTENT ? aVarD.generateMessage(chatRoom, chatLog.get_attachmentJson(), false) : c(chatRoom, chatLog.h1(), false);
            } catch (JSONException unused) {
                return null;
            }
        }

        @JvmStatic
        public final CharSequence c(C2730t chatRoom, String chatLogMessage, boolean hideProfile) {
            if (chatRoom == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(chatLogMessage);
                a aVarD = d(chatLogMessage);
                if (aVarD == a.LEAVE && jSONObject.has("kickedBy")) {
                    a.a aVar = OK.a.d;
                    JSONObject jSONObject2 = jSONObject.getJSONObject("member");
                    Intrinsics.i(jSONObject2, "getJSONObject(...)");
                    OK.a aVarA = aVar.a(jSONObject2);
                    Friend friendA = O3.q(chatRoom) ? chatRoom.U0().A(aVarA.c(), chatRoom.getLinkId(), aVarA) : chatRoom.U0().r(aVarA.c(), aVarA);
                    long jOptLong = jSONObject.optLong("kickedBy");
                    if (jOptLong > 0) {
                        return T1.m(friendA.b(), (O3.q(chatRoom) ? ls.l.B(chatRoom.U0(), jOptLong, chatRoom.getLinkId(), null, 4, null) : ls.l.s(chatRoom.U0(), jOptLong, null, 2, null)).b(), hideProfile);
                    }
                }
                return aVarD.generateMessage(chatRoom, jSONObject, hideProfile);
            } catch (JSONException unused) {
                return null;
            }
        }

        @JvmStatic
        public final a d(String message) {
            if (message == null) {
                return a.UNDEFINED;
            }
            try {
                return a(new JSONObject(message).getInt("feedType"));
            } catch (Exception unused) {
                return a.UNDEFINED;
            }
        }

        @JvmStatic
        public final boolean e(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            return Op.c.INSTANCE.b(chatLog.getType()) == Op.c.Feed && d(chatLog.h1()) == a.DRAWER_DELETED;
        }

        @JvmStatic
        public final boolean f(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            try {
                if (chatLog.v() != Op.c.Feed) {
                    return false;
                }
                if (d(chatLog.h1()) == a.UNDEFINED) {
                    return true;
                }
                String strH1 = chatLog.h1();
                if (strH1 == null) {
                    strH1 = "";
                }
                JSONObject jSONObject = new JSONObject(strH1);
                if (jSONObject.has("hidden")) {
                    return jSONObject.getBoolean("hidden");
                }
                return false;
            } catch (JSONException unused) {
                return false;
            }
        }

        @JvmStatic
        public final boolean g(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            return Op.c.INSTANCE.b(chatLog.getType()) == Op.c.Feed && d(chatLog.h1()) == a.INVITE;
        }

        @JvmStatic
        public final boolean h(a feedType) {
            Intrinsics.j(feedType, "feedType");
            return feedType == a.INVITE || feedType == a.LEAVE || feedType == a.SECRET_LEAVE || feedType == a.OPENLINK_JOIN;
        }

        public final boolean i(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            return Op.c.INSTANCE.b(chatLog.getType()) == Op.c.Feed && d(chatLog.h1()) == a.LINKIFY_GIFT_FEED;
        }

        @JvmStatic
        public final boolean j(a feedType) {
            Intrinsics.j(feedType, "feedType");
            return feedType == a.OPENLINK_JOIN;
        }

        @JvmStatic
        public final boolean k(a feedType) {
            Intrinsics.j(feedType, "feedType");
            return feedType == a.RICH_CONTENT || feedType == a.LEAVE || feedType == a.OPENLINK_JOIN;
        }

        public final boolean l(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (Op.c.INSTANCE.b(chatLog.getType()) == Op.c.Feed && d(chatLog.h1()) == a.OPENLINK_BLIND) {
                return m(chatLog.h1());
            }
            return false;
        }

        public final boolean m(String message) {
            if (message == null) {
                return false;
            }
            try {
                return Intrinsics.e(new JSONObject(message).getString("coverType"), "timechat_report");
            } catch (Exception unused) {
                return false;
            }
        }

        public final boolean n(ChatLog chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (Op.c.INSTANCE.b(chatLog.getType()) != Op.c.Feed) {
                return false;
            }
            a aVarD = d(chatLog.getMessage());
            return aVarD == a.OPENLINK_REWRITE_FEED || aVarD == a.DELETE_TO_ALL || aVarD == a.OPENLINK_ILLEGAL_BLIND || aVarD == a.TIMECHAT_SAFE_BOT_BLIND || aVarD == a.OPENLINK_BLIND || aVarD == a.MODIFY_MESSAGE || aVarD == a.OPENCHAT_REWRITES_FEED;
        }

        @JvmStatic
        public final boolean o(String attachment, long id) {
            JSONArray jSONArray;
            try {
                JSONObject jSONObject = new JSONObject(attachment);
                if (!jSONObject.has("visibleUsers") || (jSONArray = jSONObject.getJSONArray("visibleUsers")) == null) {
                    return false;
                }
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (jSONArray.getLong(i) == id) {
                        return true;
                    }
                }
            } catch (JSONException unused) {
            }
            return false;
        }

        @JvmStatic
        public final boolean p(com.kakao.talk.db.model.chatlog.c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (Op.c.INSTANCE.b(chatLog.getType()) == Op.c.Feed && d(chatLog.h1()) == a.WAREHOUSE_EVENT) {
                return q(chatLog.h1());
            }
            return false;
        }

        public final boolean q(String message) {
            if (message == null) {
                return false;
            }
            try {
                return C.INSTANCE.a(new JSONObject(message).getInt("eventType")) == C.CREATE;
            } catch (Exception unused) {
                return false;
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FeedType.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"LIp/a$n;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "UNDEFINED", "OFF", "ON", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ n[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final int value;
        public static final n UNDEFINED = new n("UNDEFINED", 0, Integer.MIN_VALUE);
        public static final n OFF = new n("OFF", 1, 1);
        public static final n ON = new n("ON", 2, 2);

        /* JADX INFO: renamed from: Ip.a$n$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: FeedType.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIp/a$n$a;", "", "<init>", "()V", "", "i", "LIp/a$n;", "a", "(I)LIp/a$n;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final n a(int i) {
                Object next;
                Iterator it = n.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((n) next).getValue() == i) {
                        break;
                    }
                }
                n nVar = (n) next;
                return nVar == null ? n.UNDEFINED : nVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ n[] $values() {
            return new n[]{UNDEFINED, OFF, ON};
        }

        static {
            n[] nVarArr$values = $values();
            $VALUES = nVarArr$values;
            $ENTRIES = EnumEntriesKt.a(nVarArr$values);
            INSTANCE = new Companion(null);
        }

        private n(String str, int i, int i2) {
            this.value = i2;
        }

        public static EnumEntries<n> getEntries() {
            return $ENTRIES;
        }

        public static n valueOf(String str) {
            return (n) Enum.valueOf(n.class, str);
        }

        public static n[] values() {
            return (n[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{UNDEFINED, LOCAL_LEAVE, INVITE, LEAVE, SECRET_LEAVE, OPENLINK_JOIN, OPENLINK_DELETE_LINK, OPENLINK_KICKED, CHAT_KICKED, CHAT_DELETED, RICH_CONTENT, STAFF_ON, STAFF_OFF, OPENLINK_REWRITE_FEED, DELETE_TO_ALL, OPENLINK_HAND_OVER_HOST, DRAWER_DELETED, WAREHOUSE_EVENT, OPENLINK_ILLEGAL_BLIND, TIMECHAT_SAFE_BOT_BLIND, OPENLINK_BLIND, CHAT_BOT_EVENT, FEED_TYPE_SET_MSGTTL, MODIFY_MESSAGE, OPENCHAT_REWRITES_FEED, MANAGER_SPEAK_MODE, LINKIFY_GIFT_FEED};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    public /* synthetic */ a(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3);
    }

    @JvmStatic
    public static final a convert(int i2) {
        return INSTANCE.a(i2);
    }

    @JvmStatic
    public static final CharSequence generateMessage(C2730t c2730t, com.kakao.talk.db.model.chatlog.c cVar) {
        return INSTANCE.b(c2730t, cVar);
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final a getFeedType(String str) {
        return INSTANCE.d(str);
    }

    @JvmStatic
    public static final boolean isDrawerDeletedFeed(com.kakao.talk.db.model.chatlog.c cVar) {
        return INSTANCE.e(cVar);
    }

    @JvmStatic
    public static final boolean isInvisibleFeed(com.kakao.talk.db.model.chatlog.c cVar) {
        return INSTANCE.f(cVar);
    }

    @JvmStatic
    public static final boolean isInviteFeed(com.kakao.talk.db.model.chatlog.c cVar) {
        return INSTANCE.g(cVar);
    }

    @JvmStatic
    public static final boolean isJoinOrLeaveFeed(a aVar) {
        return INSTANCE.h(aVar);
    }

    @JvmStatic
    public static final boolean isOpenLinkJoinFeed(a aVar) {
        return INSTANCE.j(aVar);
    }

    @JvmStatic
    public static final boolean isOpenLinkReportableFeed(a aVar) {
        return INSTANCE.k(aVar);
    }

    @JvmStatic
    public static final boolean isVisibleRichFeed(String str, long j2) {
        return INSTANCE.o(str, j2);
    }

    @JvmStatic
    public static final boolean isWarehouseCreateFeed(com.kakao.talk.db.model.chatlog.c cVar) {
        return INSTANCE.p(cVar);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    private a(String str, int i2, int i3) {
        this.value = i3;
    }

    @JvmStatic
    public static final CharSequence generateMessage(C2730t c2730t, String str, boolean z2) {
        return INSTANCE.c(c2730t, str, z2);
    }

    public CharSequence generateMessage(C2730t chatRoom, JSONObject jsonMessage, boolean hideProfile) throws JSONException {
        Intrinsics.j(chatRoom, "chatRoom");
        return null;
    }
}
