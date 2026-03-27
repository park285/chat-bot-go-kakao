package ry0;

import Ao.k;
import Bo.g;
import HU.h;
import JM.m;
import L00.a2;
import Ny0.a;
import Ry0.w;
import an.C1587i;
import android.content.Intent;
import android.util.SparseArray;
import bL.e;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import iq.EnumC2825b;
import java.util.List;
import java.util.Objects;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.EnumC0700e;
import yM.t;

/* JADX INFO: renamed from: Fp.A, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsText.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010 \u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J5\u0010*\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-J\u001b\u00100\u001a\u0004\u0018\u00010/2\b\u0010.\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u00101R$\u00108\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010E\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010:\u001a\u0004\bC\u0010\n\"\u0004\bD\u0010\u001aR\u0014\u0010.\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"LFp/A;", "LFp/k;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lorg/json/JSONObject;", "r", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "d", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "extra", "u", "(Lorg/json/JSONObject;)V", "Lhp/t;", "chatRoom", "tag", "", "isIgnoreCommonResponseStatus", "v", "(Lcom/kakao/talk/manager/send/m;Lhp/t;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Landroid/util/SparseArray;", "attachmentCacheList", "", "index", "LOp/c;", "type", "y", "(Lcom/kakao/talk/db/model/chatlog/c;Landroid/util/SparseArray;ILOp/c;)V", "w", "(Lhp/t;)V", "json", "Lan/i$b;", "t", "(Lorg/json/JSONObject;)Lan/i$b;", "e", "Ljava/lang/String;", "getTextMessage", "()Ljava/lang/String;", "setTextMessage", "(Ljava/lang/String;)V", "textMessage", "f", "Lorg/json/JSONObject;", "attachment", "g", "Landroid/util/SparseArray;", "LFp/A$a;", "h", "LFp/A$a;", "universalLogParam", "i", "c", "x", "forwardExtra", "LRy0/b;", "j", "LRy0/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class C0637A extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String textMessage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SparseArray<JSONObject> attachmentCacheList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public UniversalLogParam universalLogParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Ry0.b json;

    /* JADX INFO: renamed from: Fp.A$a, reason: from toString */
    /* JADX INFO: compiled from: ConnectionOsText.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001b\u0010\u001e¨\u0006\u001f"}, d2 = {"LFp/A$a;", "", "", "chatLogId", "", "isSender", "", "clickUrl", "Lan/i$b;", "logData", "<init>", "(JLjava/lang/Boolean;Ljava/lang/String;Lan/i$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "c", "Ljava/lang/String;", "Lan/i$b;", "()Lan/i$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UniversalLogParam {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long chatLogId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean isSender;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String clickUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final C1587i.UniversalLogData logData;

        public UniversalLogParam(long j, Boolean bool, String str, C1587i.UniversalLogData universalLogData) {
            this.chatLogId = j;
            this.isSender = bool;
            this.clickUrl = str;
            this.logData = universalLogData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getChatLogId() {
            return this.chatLogId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getClickUrl() {
            return this.clickUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final C1587i.UniversalLogData getLogData() {
            return this.logData;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getIsSender() {
            return this.isSender;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UniversalLogParam)) {
                return false;
            }
            UniversalLogParam universalLogParam = (UniversalLogParam) other;
            return this.chatLogId == universalLogParam.chatLogId && Intrinsics.e(this.isSender, universalLogParam.isSender) && Intrinsics.e(this.clickUrl, universalLogParam.clickUrl) && Intrinsics.e(this.logData, universalLogParam.logData);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.chatLogId) * 31;
            Boolean bool = this.isSender;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.clickUrl;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            C1587i.UniversalLogData universalLogData = this.logData;
            return iHashCode3 + (universalLogData != null ? universalLogData.hashCode() : 0);
        }

        public String toString() {
            return "UniversalLogParam(chatLogId=" + this.chatLogId + ", isSender=" + this.isSender + ", clickUrl=" + this.clickUrl + ", logData=" + this.logData + ")";
        }
    }

    /* JADX INFO: renamed from: Fp.A$b */
    /* JADX INFO: compiled from: ConnectionOsText.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Op.c.values().length];
            try {
                iArr[Op.c.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Op.c.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Op.c.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Op.c.Audio.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: Fp.A$c */
    /* JADX INFO: compiled from: ConnectionOsText.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/A$c", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements m {
        public final /* synthetic */ m b;

        public c(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(com.kakao.talk.db.model.chatlog.c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            if (C0637A.this.getForwardExtra() == null && chatLog != null) {
                C0637A c0637a = C0637A.this;
                c0637a.y(chatLog, c0637a.attachmentCacheList, 0, Op.c.Text);
                JSONObject jSONObjectA = e.a.a(chatLog);
                if (jSONObjectA != null) {
                    C0637A.this.u(jSONObjectA);
                }
            }
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, EnumC0700e.INSTANCE.c(chatLog != null ? chatLog.v() : null, chatLog != null ? chatLog.get_attachmentJson() : null));
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX INFO: renamed from: Fp.A$d */
    /* JADX INFO: compiled from: ConnectionOsText.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Fp/A$d", "Lcom/kakao/talk/manager/send/m;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "status", "", "message", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements m {
        public final /* synthetic */ m b;

        public d(m mVar) {
            this.b = mVar;
        }

        public void onCompleted(com.kakao.talk.db.model.chatlog.c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            Intrinsics.j(sharedChatType, "sharedChatType");
            if (C0637A.this.getForwardExtra() == null && chatLog != null) {
                C0637A c0637a = C0637A.this;
                c0637a.y(chatLog, c0637a.attachmentCacheList, 0, Op.c.Text);
                JSONObject jSONObjectA = e.a.a(chatLog);
                if (jSONObjectA != null) {
                    C0637A.this.u(jSONObjectA);
                }
            }
            m mVar = this.b;
            if (mVar != null) {
                mVar.onCompleted(chatLog, chatRoomId, EnumC0700e.INSTANCE.c(chatLog != null ? chatLog.v() : null, chatLog != null ? chatLog.get_attachmentJson() : null));
            }
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            m mVar = this.b;
            if (mVar != null) {
                mVar.onException(e);
            }
        }

        public void onFailed(int status, String message) {
            m mVar = this.b;
            if (mVar != null) {
                mVar.onFailed(status, message);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0637A(Intent intent) throws ConnectValidationException {
        super(intent);
        Intrinsics.j(intent, "intent");
        this.attachmentCacheList = new SparseArray<>();
        Ry0.b bVarB = w.b((Ry0.b) null, new Function1() { // from class: Fp.z
            public final Object invoke(Object obj) {
                return C0637A.s((Ry0.e) obj);
            }
        }, 1, (Object) null);
        this.json = bVarB;
        if (!intent.hasExtra("android.intent.extra.TEXT")) {
            throw new ConnectValidationException(2132019378);
        }
        this.textMessage = intent.getStringExtra("android.intent.extra.TEXT");
        String stringExtra = intent.getStringExtra("android.intent.extra.SUBJECT");
        if (stringExtra != null && !StringsKt__StringsKt.z0(stringExtra)) {
            this.textMessage = stringExtra + " - " + this.textMessage;
        }
        String stringExtra2 = intent.getStringExtra("EXTRA_PACKAGE");
        if (stringExtra2 == null || StringsKt__StringsKt.z0(stringExtra2)) {
            stringExtra2 = a2.a.a();
            intent.putExtra("EXTRA_PACKAGE", stringExtra2);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("callingPkg", stringExtra2);
            if (intent.hasExtra("inapp")) {
                jSONObject.put("inapp", true);
            }
            if (intent.hasExtra("bzc")) {
                jSONObject.put("bzc", intent.getStringExtra("bzc"));
            }
            String stringExtra3 = intent.getStringExtra("EXTRA_CHAT_ATTACHMENT");
            if (stringExtra3 != null && !StringsKt__StringsKt.z0(stringExtra3)) {
                JSONObject jSONObject2 = new JSONObject(stringExtra3);
                if (jSONObject2.has("inapp")) {
                    jSONObject.put("inapp", jSONObject2.getBoolean("inapp"));
                }
                if (!jSONObject2.isNull("emojis")) {
                    try {
                        EmojiAttachment emojiAttachmentR = k.r(jSONObject2.getString("emojis"));
                        if (emojiAttachmentR != null) {
                            List listG = t.C().getEmojiManager().g(emojiAttachmentR.c());
                            if (!listG.isEmpty()) {
                                EmojiAttachment emojiAttachment = new EmojiAttachment(g.a(listG), g.c(listG), listG);
                                bVarB.a();
                                String strB = bVarB.b(a.u(EmojiAttachment.INSTANCE.serializer()), emojiAttachment);
                                String str = this.textMessage;
                                Bo.a.a(emojiAttachment, str == null ? "" : str, m.b.H);
                                jSONObject.put("emojis", new JSONObject(strB));
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (jSONObject2.has("markdown")) {
                    jSONObject.put("markdown", jSONObject2.optBoolean("markdown"));
                }
                if (jSONObject2.has("spoilers")) {
                    try {
                        String string = jSONObject2.getString("spoilers");
                        Intrinsics.g(string);
                        if (!k.B(string).isEmpty()) {
                            jSONObject.put("spoilers", new JSONArray(string));
                        }
                    } catch (Exception unused2) {
                    }
                }
                C1587i.UniversalLogData universalLogDataT = t(jSONObject2);
                if (universalLogDataT != null) {
                    this.universalLogParam = new UniversalLogParam(intent.getLongExtra("EXTRA_CHAT_LOG_ID", 0L), Boolean.valueOf(intent.getBooleanExtra("EXTRA_CHAT_LOG_IS_SENDER", true)), intent.getStringExtra("EXTRA_CHAT_LOG_SCRAP_URL"), universalLogDataT);
                }
            }
            Objects.toString(this.attachment);
            this.attachment = jSONObject;
        } catch (JSONException unused3) {
        }
    }

    public static final Unit s(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.g(true);
        eVar.h(true);
        return Unit.a;
    }

    @Override // ry0.InterfaceC0663c
    public void a(com.kakao.talk.manager.send.m listener, long userId) {
        EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
        if (userId == h.a.t()) {
            enumC2843a = EnumC2843a.Memo;
        }
        v(new c(listener), C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId}), null, "B", true);
    }

    @Override // ry0.InterfaceC0663c
    public void b(com.kakao.talk.manager.send.m listener, long chatRoomId) {
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
        if (c2730tD0 != null) {
            v(new d(listener), c2730tD0, null, "B", true);
        } else if (listener != null) {
            listener.onFailed(-1000, "chatRoom is not found");
        }
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0669i
    public void d(com.kakao.talk.manager.send.m listener, String reason) {
        v(listener, C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null), reason, "CM", false);
    }

    public final JSONObject r() {
        JSONObject jSONObject = this.attachment;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final C1587i.UniversalLogData t(JSONObject json) {
        Object objB;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        try {
            Result.Companion companion = Result.D;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (json != null && (strOptString = json.optString("universalScrapData")) != null) {
            if (StringsKt__StringsKt.z0(strOptString)) {
                strOptString = null;
            }
            if (strOptString == null || (jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("universal")) == null) {
                return null;
            }
            Object objOpt = jSONObjectOptJSONObject.opt("TID");
            String str = objOpt instanceof String ? (String) objOpt : null;
            UniversalPublicData universalPublicDataJ = sn.b.a.j(jSONObjectOptJSONObject);
            objB = Result.b(new C1587i.UniversalLogData(universalPublicDataJ != null ? universalPublicDataJ.getSID() : null, universalPublicDataJ != null ? universalPublicDataJ.getDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getSDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getTDID() : null, universalPublicDataJ != null ? universalPublicDataJ.getVENDOR() : null, universalPublicDataJ != null ? universalPublicDataJ.getRF() : null, universalPublicDataJ != null ? universalPublicDataJ.getEXT() : null, str, null, 256, null));
            return (C1587i.UniversalLogData) (Result.g(objB) ? null : objB);
        }
        return null;
    }

    public final void u(JSONObject extra) {
        Intrinsics.j(extra, "extra");
        if (getForwardExtra() == null) {
            x(extra);
        }
    }

    public final void v(com.kakao.talk.manager.send.m listener, C2730t chatRoom, String reason, String tag, boolean isIgnoreCommonResponseStatus) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(tag, "tag");
        ChatSendingLogRequest.f.u(chatRoom, new ChatSendingLog.b(chatRoom.getId(), Op.c.Text, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(r()).m(reason).f(getForwardExtra()).j(this.textMessage).l(getClass(), tag).b(), ChatSendingLogRequest.c.Connect, listener, isIgnoreCommonResponseStatus);
        w(chatRoom);
    }

    public final void w(C2730t chatRoom) {
        String strD;
        UniversalLogParam universalLogParam = this.universalLogParam;
        if (universalLogParam != null) {
            C1587i.a.d(C1587i.a.SHARE, chatRoom, Long.valueOf(universalLogParam.getChatLogId()), Op.c.Text.getValue(), universalLogParam.getIsSender(), universalLogParam.getClickUrl(), universalLogParam.getLogData(), (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : null);
            return;
        }
        N20.d dVar = N20.d.a;
        String strC = dVar.c(this.textMessage);
        if (strC == null || StringsKt__StringsKt.z0(strC) || (strD = dVar.d(strC)) == null || StringsKt__StringsKt.z0(strD)) {
            return;
        }
        String strSubstring = strD.substring(0, kotlin.ranges.b.m(strD.length(), 1500));
        Intrinsics.i(strSubstring, "substring(...)");
        C1587i.a.d(C1587i.a.SHARE, chatRoom, null, Op.c.Text.getValue(), null, null, new C1587i.UniversalLogData("talkscrap", strSubstring, null, null, null, null, null, null, null, 508, null), (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : null);
    }

    public void x(JSONObject jSONObject) {
        this.forwardExtra = jSONObject;
    }

    public final void y(com.kakao.talk.db.model.chatlog.c chatLog, SparseArray<JSONObject> attachmentCacheList, int index, Op.c type) {
        String attachment;
        Intrinsics.j(attachmentCacheList, "attachmentCacheList");
        Intrinsics.j(type, "type");
        synchronized (attachmentCacheList) {
            try {
                if (attachmentCacheList.get(index) == null) {
                    if (chatLog != null) {
                        try {
                            attachment = chatLog.getAttachment();
                        } catch (JSONException unused) {
                        }
                    } else {
                        attachment = null;
                    }
                    if (attachment != null && !StringsKt__StringsKt.z0(attachment)) {
                        JSONObject jSONObject = new JSONObject(attachment);
                        JSONObject jSONObject2 = new JSONObject();
                        long j = jSONObject.getLong("s");
                        int i = b.a[type.ordinal()];
                        if (i == 1) {
                            jSONObject2.put("k", jSONObject.getString("k"));
                            jSONObject2.put("width", jSONObject.getInt("w"));
                            jSONObject2.put("height", jSONObject.getInt("h"));
                        } else if (i == 2) {
                            jSONObject2.put("tk", jSONObject.getString("tk"));
                            jSONObject2.put("width", jSONObject.getInt("w"));
                            jSONObject2.put("height", jSONObject.getInt("h"));
                            jSONObject2.put("d", jSONObject.getInt("d"));
                        } else if (i == 3) {
                            jSONObject2.put("k", jSONObject.getString("k"));
                            jSONObject2.put("path", jSONObject.getString("path"));
                            jSONObject2.put("url", jSONObject.getString("url"));
                        } else if (i != 4) {
                            Unit unit = Unit.a;
                        } else {
                            jSONObject2.put("k", jSONObject.getString("k"));
                            jSONObject2.put("d", jSONObject.getString("d"));
                            jSONObject2.put("url", jSONObject.getString("url"));
                            jSONObject2.put("expire", jSONObject.getString("expire"));
                        }
                        jSONObject2.put("s", j);
                        if (jSONObject.has("callingPkg")) {
                            jSONObject2.put("callingPkg", jSONObject.getString("callingPkg"));
                        }
                        attachmentCacheList.put(index, jSONObject2);
                    }
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
