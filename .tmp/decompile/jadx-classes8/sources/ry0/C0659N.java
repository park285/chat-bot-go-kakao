package ry0;

import HU.f;
import Op.c;
import android.net.Uri;
import android.util.SparseArray;
import bL.e;
import com.kakao.talk.manager.send.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.EnumC0700e;
import ry0.InterfaceC0696a;

/* JADX INFO: renamed from: Fp.N, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaBatchBroadcastWorker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u0097\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\\\b\u0002\u0010\u0011\u001aV\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u00100\u000fj*\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u0010`\u0010\u0012\\\b\u0002\u0010\u0012\u001aV\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u00100\u000fj*\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u0010`\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u001b\u0010 \u001a\u00020\u0013*\u00020\u00052\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/Rh\u0010\u0011\u001aV\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u00100\u000fj*\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u0010`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101Rh\u0010\u0012\u001aV\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u00100\u000fj*\u0012\u0004\u0012\u00020\r\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u0010`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00103R<\u00105\u001a*\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0005040\u000fj\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000504`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010:R\u0014\u0010=\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:¨\u0006>"}, d2 = {"LFp/N;", "", "LGp/a;", "targetId", "", "Landroid/net/Uri;", "uriList", "", "message", "Lorg/json/JSONObject;", "originAttachment", "originForwardExtra", "Landroid/util/SparseArray;", "LOp/c;", "chatLogTypeList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mapAttachment", "mapForwardExtra", "", "isReUpload", "Lcom/kakao/talk/manager/send/m;", "listener", "<init>", "(LGp/a;Ljava/util/List;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Landroid/util/SparseArray;Ljava/util/HashMap;Ljava/util/HashMap;ZLcom/kakao/talk/manager/send/m;)V", "", "h", "()V", "j", "k", "l", "type", "i", "(Landroid/net/Uri;LOp/c;)Z", "list", "m", "(LOp/c;Ljava/util/List;)V", "a", "LGp/a;", "b", "Ljava/util/List;", "c", "Ljava/lang/String;", "d", "Lorg/json/JSONObject;", "e", "f", "Landroid/util/SparseArray;", "g", "Ljava/util/HashMap;", "Z", "Lcom/kakao/talk/manager/send/m;", "", "mapMedia", "", "I", "totalSize", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "successCount", "n", "failCount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0659N {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0696a targetId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<Uri> uriList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String message;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JSONObject originAttachment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public JSONObject originForwardExtra;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SparseArray<c> chatLogTypeList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HashMap<c, HashMap<Uri, JSONObject>> mapAttachment;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<c, HashMap<Uri, JSONObject>> mapForwardExtra;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean isReUpload;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final m listener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final HashMap<c, List<Uri>> mapMedia;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int totalSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final AtomicInteger successCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final AtomicInteger failCount;

    /* JADX INFO: renamed from: Fp.N$a */
    /* JADX INFO: compiled from: MediaBatchBroadcastWorker.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0019\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"LFp/N$a;", "Lcom/kakao/talk/manager/send/m;", "LOp/c;", "type", "Landroid/net/Uri;", "uri", "<init>", "(LFp/N;LOp/c;Landroid/net/Uri;)V", "", "status", "", "message", "", "onFailed", "(ILjava/lang/String;)V", "", "e", "onException", "(Ljava/lang/Throwable;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "chatRoomId", "LGp/e;", "sharedChatType", "onCompleted", "(Lcom/kakao/talk/db/model/chatlog/c;JLGp/e;)V", "", "success", "a", "(ZLcom/kakao/talk/db/model/chatlog/c;)V", "LOp/c;", "b", "Landroid/net/Uri;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final c type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Uri uri;
        public final /* synthetic */ C0659N c;

        /* JADX INFO: renamed from: Fp.N$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaBatchBroadcastWorker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0024a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Photo.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.Video.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.Text.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.Audio.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.File.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        public a(C0659N c0659n, c cVar, Uri uri) {
            Intrinsics.j(cVar, "type");
            Intrinsics.j(uri, "uri");
            this.c = c0659n;
            this.type = cVar;
            this.uri = uri;
        }

        public final synchronized void a(boolean success, com.kakao.talk.db.model.chatlog.c chatLog) {
            int iIncrementAndGet;
            int iIncrementAndGet2;
            try {
                if (success) {
                    iIncrementAndGet = this.c.successCount.incrementAndGet();
                    iIncrementAndGet2 = this.c.failCount.get();
                } else {
                    iIncrementAndGet = this.c.successCount.get();
                    iIncrementAndGet2 = this.c.failCount.incrementAndGet();
                }
                if (iIncrementAndGet + iIncrementAndGet2 == this.c.totalSize) {
                    if (this.c.failCount.get() > 0) {
                        m mVar = this.c.listener;
                        if (mVar != null) {
                            mVar.onFailed(0, (String) null);
                        }
                    } else {
                        m mVar2 = this.c.listener;
                        if (mVar2 != null) {
                            mVar2.onCompleted(chatLog, 0L, EnumC0700e.INSTANCE.c(chatLog != null ? chatLog.v() : null, chatLog != null ? chatLog.get_attachmentJson() : null));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public void onCompleted(com.kakao.talk.db.model.chatlog.c chatLog, long chatRoomId, EnumC0700e sharedChatType) {
            HashMap map;
            Intrinsics.j(sharedChatType, "sharedChatType");
            HashMap map2 = this.c.mapAttachment;
            C0659N c0659n = this.c;
            synchronized (map2) {
                if (chatLog != null) {
                    try {
                        JSONObject jSONObjectA = e.a.a(chatLog);
                        if (jSONObjectA != null) {
                            if (!c0659n.mapForwardExtra.containsKey(this.type)) {
                                c0659n.mapForwardExtra.put(this.type, new HashMap());
                            }
                            if (!c0659n.isReUpload && (map = (HashMap) c0659n.mapForwardExtra.get(this.type)) != null) {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                HashMap map3 = (HashMap) c0659n.mapAttachment.get(this.type);
                String attachment = null;
                if ((map3 != null ? (JSONObject) map3.get(this.uri) : null) == null) {
                    if (chatLog != null) {
                        try {
                            attachment = chatLog.getAttachment();
                        } catch (JSONException unused) {
                        }
                    }
                    if (attachment != null && !StringsKt__StringsKt.z0(attachment)) {
                        JSONObject jSONObject = new JSONObject(attachment);
                        JSONObject jSONObject2 = new JSONObject();
                        int i = C0024a.a[this.type.ordinal()];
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
                        } else if (i == 4) {
                            jSONObject2.put("k", jSONObject.getString("k"));
                            jSONObject2.put("d", jSONObject.getString("d"));
                            jSONObject2.put("url", jSONObject.getString("url"));
                            jSONObject2.put("expire", jSONObject.getString("expire"));
                        } else if (i != 5) {
                            Unit unit = Unit.a;
                        } else {
                            jSONObject2.put("k", jSONObject.getString("k"));
                            jSONObject2.put("name", jSONObject.getString("name"));
                            jSONObject2.put("url", jSONObject.getString("url"));
                            jSONObject2.put("size", jSONObject.getLong("size"));
                            jSONObject2.put("expire", jSONObject.getLong("expire"));
                        }
                        if (jSONObject.has("s")) {
                            jSONObject2.put("s", jSONObject.getLong("s"));
                        }
                        if (jSONObject.has("callingPkg")) {
                            jSONObject2.put("callingPkg", jSONObject.getString("callingPkg"));
                        }
                        if (!c0659n.mapAttachment.containsKey(this.type)) {
                            c0659n.mapAttachment.put(this.type, new HashMap());
                        }
                        HashMap map4 = (HashMap) c0659n.mapAttachment.get(this.type);
                        if (map4 != null) {
                        }
                    }
                }
                Unit unit2 = Unit.a;
            }
            a(true, chatLog);
        }

        public void onException(Throwable e) {
            Intrinsics.j(e, "e");
            a(false, null);
        }

        public void onFailed(int status, String message) {
            a(false, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0659N(InterfaceC0696a interfaceC0696a, List<? extends Uri> list, String str, JSONObject jSONObject, JSONObject jSONObject2, SparseArray<c> sparseArray, HashMap<c, HashMap<Uri, JSONObject>> map, HashMap<c, HashMap<Uri, JSONObject>> map2, boolean z, m mVar) {
        Intrinsics.j(interfaceC0696a, "targetId");
        Intrinsics.j(list, "uriList");
        Intrinsics.j(sparseArray, "chatLogTypeList");
        Intrinsics.j(map, "mapAttachment");
        Intrinsics.j(map2, "mapForwardExtra");
        this.targetId = interfaceC0696a;
        this.uriList = list;
        this.message = str;
        this.originAttachment = jSONObject;
        this.originForwardExtra = jSONObject2;
        this.chatLogTypeList = sparseArray;
        this.mapAttachment = map;
        this.mapForwardExtra = map2;
        this.isReUpload = z;
        this.listener = mVar;
        this.mapMedia = new HashMap<>();
        this.successCount = new AtomicInteger();
        this.failCount = new AtomicInteger();
    }

    public final void h() {
        l();
        k();
        j();
        if (this.totalSize <= 0) {
            m mVar = this.listener;
            if (mVar != null) {
                mVar.onFailed(0, (String) null);
                return;
            }
            return;
        }
        Set<c> setKeySet = this.mapMedia.keySet();
        Intrinsics.i(setKeySet, "<get-keys>(...)");
        for (c cVar : setKeySet) {
            if (cVar == c.MultiPhoto) {
                Intrinsics.g(cVar);
                List<Uri> list = this.mapMedia.get(cVar);
                Intrinsics.g(list);
                m(cVar, CollectionsKt.toList(list));
            } else {
                List<Uri> list2 = this.mapMedia.get(cVar);
                if (list2 != null) {
                    int i = 0;
                    for (Object obj : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Intrinsics.g(cVar);
                        m(cVar, i.listOf((Uri) obj));
                        i = i2;
                    }
                }
            }
        }
    }

    public final boolean i(Uri uri, c cVar) {
        HashMap<Uri, JSONObject> map = this.mapAttachment.get(cVar);
        if (map != null) {
            return map.containsKey(uri);
        }
        return false;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void j() {
        JSONObject jSONObject = this.originForwardExtra;
        if (jSONObject == null || this.mapForwardExtra.get(this.chatLogTypeList.get(0)) != null) {
            return;
        }
        HashMap<c, HashMap<Uri, JSONObject>> map = this.mapForwardExtra;
        c cVar = this.chatLogTypeList.get(0);
        HashMap<Uri, JSONObject> map2 = new HashMap<>();
        if (this.chatLogTypeList.get(0) == c.MultiPhoto) {
            map2.put(Uri.parse("MultiPhoto"), jSONObject);
        } else {
            map2.put(this.uriList.get(0), jSONObject);
        }
        map.put(cVar, map2);
    }

    public final void k() {
        Set<c> setKeySet = this.mapMedia.keySet();
        Intrinsics.i(setKeySet, "<get-keys>(...)");
        int size = 0;
        for (c cVar : setKeySet) {
            if (cVar == c.MultiPhoto) {
                size++;
            } else {
                List<Uri> list = this.mapMedia.get(cVar);
                size += list != null ? list.size() : 0;
            }
        }
        this.totalSize = size;
    }

    public final void l() {
        List<Uri> list = this.uriList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Uri uri = (Uri) obj;
            c cVar = this.chatLogTypeList.get(i);
            if (!this.mapMedia.containsKey(cVar)) {
                this.mapMedia.put(cVar, new ArrayList());
            }
            List<Uri> list2 = this.mapMedia.get(cVar);
            arrayList.add(list2 != null ? Boolean.valueOf(list2.add(uri)) : null);
            i = i2;
        }
        HashMap<c, List<Uri>> map = this.mapMedia;
        c cVar2 = c.Photo;
        if (map.containsKey(cVar2)) {
            List<Uri> list3 = this.mapMedia.get(cVar2);
            if ((list3 != null ? list3.size() : 0) <= 1 || !f.a.w2()) {
                return;
            }
            HashMap<c, List<Uri>> map2 = this.mapMedia;
            c cVar3 = c.MultiPhoto;
            List<Uri> list4 = map2.get(cVar2);
            Intrinsics.g(list4);
            map2.put(cVar3, list4);
            this.mapMedia.remove(cVar2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(Op.c r26, java.util.List<? extends android.net.Uri> r27) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0659N.m(Op.c, java.util.List):void");
    }
}
