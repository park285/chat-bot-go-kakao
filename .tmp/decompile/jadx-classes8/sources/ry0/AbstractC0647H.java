package ry0;

import Ao.k;
import Op.c;
import Qy0.Y0;
import Qy0.f;
import Ry0.b;
import android.content.Intent;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.drawer.model.share.DriveShareInfo;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.manager.send.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2730t;

/* JADX INFO: renamed from: Fp.H, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionTalkDrawer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b!\u0010\u001eJ5\u0010#\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b+\u0010)R\"\u00103\u001a\u00020,8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001f048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\"\u0010\"\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u00108\"\u0004\bG\u0010:R\"\u0010O\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010U\u001a\u00020\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010\u0011\"\u0004\bS\u0010TR*\u0010Z\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u00106\u001a\u0004\bX\u00108\"\u0004\bY\u0010:R$\u0010`\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010\fR$\u0010d\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010^\"\u0004\bc\u0010\f¨\u0006e"}, d2 = {"LFp/H;", "LFp/k;", "LFp/i;", "LFp/c;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lorg/json/JSONObject;", "jsonObject", "", "C", "(Lorg/json/JSONObject;)V", "B", "D", "", "E", "()Z", "Lhp/t;", "chatRoom", "", "receiver", "Lcom/kakao/talk/manager/send/m;", "listener", "r", "(Lhp/t;Ljava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "", "", "mediaIds", "s", "(Lhp/t;Ljava/util/List;Lcom/kakao/talk/manager/send/m;)V", "Lcom/kakao/talk/drawer/model/share/DriveShareInfo;", "cloudShareList", "u", "contentLogId", "q", "(Lhp/t;JLjava/lang/Long;Lcom/kakao/talk/manager/send/m;)V", "", "type", "attachment", "H", "(ILjava/lang/String;)V", "rawAttachment", "p", "LOp/c;", "e", "LOp/c;", "w", "()LOp/c;", "setChatMessageType", "(LOp/c;)V", "chatMessageType", "", "f", "Ljava/util/List;", "getMediaIds", "()Ljava/util/List;", "setMediaIds", "(Ljava/util/List;)V", "g", "getDriveShareList", "setDriveShareList", "driveShareList", "h", "J", "getContentLogId", "()J", "setContentLogId", "(J)V", "i", "A", "setTokens", "tokens", "j", "Ljava/lang/String;", "y", "()Ljava/lang/String;", "G", "(Ljava/lang/String;)V", "message", "k", "Z", "x", "setMarkdown", "(Z)V", "markdown", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "l", "z", "setSpoilers", "spoilers", "m", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "F", "forwardExtra", "n", "v", "setAttachmentCache", "attachmentCache", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC0647H extends AbstractC0671k implements InterfaceC0669i, InterfaceC0663c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public c chatMessageType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> mediaIds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<DriveShareInfo> driveShareList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long contentLogId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<String> tokens;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String message;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean markdown;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<Spoiler> spoilers;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public JSONObject attachmentCache;

    /* JADX INFO: renamed from: Fp.H$a */
    /* JADX INFO: compiled from: ConnectionTalkDrawer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Photo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.MultiPhoto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.Video.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.Text.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.File.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.Audio.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0647H(Intent intent) throws JSONException, ConnectValidationException {
        JSONObject jSONObjectC0;
        super(intent);
        Intrinsics.j(intent, "intent");
        this.chatMessageType = c.UNDEFINED;
        this.mediaIds = new ArrayList();
        this.driveShareList = new ArrayList();
        this.contentLogId = -1L;
        this.tokens = new ArrayList();
        this.message = "";
        if (!intent.hasExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY")) {
            throw new ConnectValidationException(2132019378);
        }
        long longExtra = intent.getLongExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY", 0L);
        this.chatMessageType = c.INSTANCE.b(intent.getIntExtra("EXTRA_CHAT_MESSAGE_TYPE_VALUE", -9999));
        if (longExtra == 0 || (jSONObjectC0 = ShareManager.C0(longExtra)) == null) {
            return;
        }
        if (jSONObjectC0.has("media_ids")) {
            C(jSONObjectC0);
        } else if (jSONObjectC0.has("drive_share_list")) {
            B(jSONObjectC0);
        } else if (jSONObjectC0.has("contentLogId")) {
            this.contentLogId = jSONObjectC0.optLong("contentLogId", -1L);
            this.message = jSONObjectC0.optString("message", "");
            try {
                Result.Companion companion = Result.D;
                JSONObject jSONObject = new JSONObject(jSONObjectC0.optString("attachment"));
                this.markdown = jSONObject.optBoolean("markdown", false);
                if (jSONObject.has("spoilers")) {
                    String string = jSONObject.getString("spoilers");
                    Intrinsics.i(string, "getString(...)");
                    this.spoilers = k.B(string);
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
            D(jSONObjectC0);
        }
        F(jSONObjectC0);
    }

    public static /* synthetic */ void t(AbstractC0647H abstractC0647H, C2730t c2730t, Long l, m mVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forward");
        }
        if ((i & 2) != 0) {
            l = null;
        }
        abstractC0647H.r(c2730t, l, mVar);
    }

    public final List<String> A() {
        return this.tokens;
    }

    public final void B(JSONObject jsonObject) throws JSONException {
        JSONArray jSONArray = jsonObject.getJSONArray("drive_share_list");
        b.a aVar = b.d;
        String string = jSONArray.toString();
        Intrinsics.i(string, "toString(...)");
        aVar.a();
        this.driveShareList.addAll((List) aVar.c(new f(DriveShareInfo.INSTANCE.serializer()), string));
    }

    public final void C(JSONObject jsonObject) throws JSONException {
        JSONArray jSONArray = jsonObject.getJSONArray("media_ids");
        b.a aVar = b.d;
        String string = jSONArray.toString();
        Intrinsics.i(string, "toString(...)");
        aVar.a();
        this.mediaIds.addAll((List) aVar.c(new f(Y0.a), string));
    }

    public final void D(JSONObject jsonObject) throws JSONException {
        if (jsonObject.has("k")) {
            List<String> list = this.tokens;
            String string = jsonObject.getString("k");
            Intrinsics.i(string, "getString(...)");
            list.add(string);
            return;
        }
        if (jsonObject.has("kl")) {
            JSONArray jSONArray = jsonObject.getJSONArray("kl");
            b.a aVar = b.d;
            String string2 = jSONArray.toString();
            Intrinsics.i(string2, "toString(...)");
            aVar.a();
            this.tokens.addAll((List) aVar.c(new f(Y0.a), string2));
        }
    }

    public final boolean E() {
        return (this.mediaIds.isEmpty() && this.contentLogId <= 0 && this.driveShareList.isEmpty()) ? false : true;
    }

    public void F(JSONObject jSONObject) {
        this.forwardExtra = jSONObject;
    }

    public final void G(String str) {
        Intrinsics.j(str, "<set-?>");
        this.message = str;
    }

    public final void H(int type, String attachment) throws JSONException {
        JSONObject forwardExtra = getForwardExtra();
        if (attachment == null || forwardExtra == null) {
            return;
        }
        Pair pair = type == c.Video.getValue() ? new Pair(new JSONObject(attachment).optString("tk"), forwardExtra.optString("k")) : type == c.MultiPhoto.getValue() ? new Pair(new JSONObject(attachment).optString("kl"), forwardExtra.optString("k")) : new Pair(new JSONObject(attachment).optString("k"), forwardExtra.optString("k"));
        Object objG = pair.g();
        Intrinsics.i(objG, "<get-first>(...)");
        if (((CharSequence) objG).length() <= 0 || Intrinsics.e(pair.g(), pair.h())) {
            return;
        }
        forwardExtra.put("k", pair.g());
        forwardExtra.put("attachment", attachment);
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    public final synchronized void p(int type, String rawAttachment) {
        if (rawAttachment != null) {
            try {
                JSONObject jSONObject = new JSONObject(rawAttachment);
                JSONObject jSONObject2 = new JSONObject();
                switch (a.a[c.INSTANCE.b(type).ordinal()]) {
                    case 1:
                        jSONObject2.put("k", jSONObject.getString("k"));
                        jSONObject2.put("width", jSONObject.getInt("w"));
                        jSONObject2.put("height", jSONObject.getInt("h"));
                        break;
                    case 2:
                        jSONObject2.put("kl", jSONObject.getJSONArray("kl"));
                        jSONObject2.put("sl", jSONObject.getJSONArray("sl"));
                        jSONObject2.put("hl", jSONObject.getJSONArray("hl"));
                        jSONObject2.put("wl", jSONObject.getJSONArray("wl"));
                        jSONObject2.put("mtl", jSONObject.getJSONArray("mtl"));
                        break;
                    case 3:
                        jSONObject2.put("tk", jSONObject.getString("tk"));
                        jSONObject2.put("width", jSONObject.getInt("w"));
                        jSONObject2.put("height", jSONObject.getInt("h"));
                        jSONObject2.put("d", jSONObject.getInt("d"));
                        break;
                    case 4:
                        jSONObject2.put("k", jSONObject.getString("k"));
                        jSONObject2.put("path", jSONObject.getString("path"));
                        jSONObject2.put("markdown", jSONObject.getBoolean("markdown"));
                        break;
                    case 5:
                        jSONObject2.put("k", jSONObject.getString("k"));
                        jSONObject2.put("name", jSONObject.getString("name"));
                        jSONObject2.put("url", jSONObject.getString("url"));
                        jSONObject2.put("size", jSONObject.getLong("size"));
                        jSONObject2.put("expire", jSONObject.getLong("expire"));
                        break;
                    case 6:
                        jSONObject2.put("k", jSONObject.getString("k"));
                        jSONObject2.put("d", jSONObject.getString("d"));
                        jSONObject2.put("url", jSONObject.getString("url"));
                        jSONObject2.put("expire", jSONObject.getString("expire"));
                        break;
                    default:
                        Unit unit = Unit.a;
                        break;
                }
                if (jSONObject.has("s")) {
                    jSONObject2.put("s", jSONObject.getLong("s"));
                }
                if (jSONObject.has("callingPkg")) {
                    jSONObject2.put("callingPkg", jSONObject.getString("callingPkg"));
                }
                this.attachmentCache = jSONObject2;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void q(C2730t chatRoom, long contentLogId, Long receiver, m listener);

    public final void r(C2730t chatRoom, Long receiver, m listener) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (!this.mediaIds.isEmpty()) {
            s(chatRoom, this.mediaIds, listener);
        } else if (this.driveShareList.isEmpty()) {
            q(chatRoom, this.contentLogId, receiver, listener);
        } else {
            u(chatRoom, this.driveShareList, listener);
        }
    }

    public abstract void s(C2730t chatRoom, List<String> mediaIds, m listener);

    public void u(C2730t chatRoom, List<DriveShareInfo> cloudShareList, m listener) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(cloudShareList, "cloudShareList");
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final JSONObject getAttachmentCache() {
        return this.attachmentCache;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final c getChatMessageType() {
        return this.chatMessageType;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final boolean getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<Spoiler> z() {
        return this.spoilers;
    }
}
