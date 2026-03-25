package ry0;

import Ao.d;
import HU.f;
import HU.h;
import L00.a1;
import L00.a2;
import Op.c;
import RL.c;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import com.kakao.talk.activity.b;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import com.kakao.talk.util.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import pT.n;
import ry0.AbstractC0671k;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.EnumC1925a;
import ry0.InterfaceC0696a;

/* JADX INFO: renamed from: Fp.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsStream.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010&\u001a*\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0$0\"j\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0$`%2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'R*\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010-R$\u00103\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\t\"\u0004\b1\u00102R(\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0007048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020#048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106Rh\u0010@\u001aV\u0012\u0004\u0012\u00020#\u0012 \u0012\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\"j\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007`%0\"j*\u0012\u0004\u0012\u00020#\u0012 \u0012\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\"j\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007`%`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?Rh\u0010B\u001aV\u0012\u0004\u0012\u00020#\u0012 \u0012\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\"j\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007`%0\"j*\u0012\u0004\u0012\u00020#\u0012 \u0012\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\"j\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007`%`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010E\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"LFp/y;", "LFp/k;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lorg/json/JSONObject;", "p", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoom", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "u", "()Z", "", "Landroid/net/Uri;", "uriList", "Ljava/util/HashMap;", "LOp/c;", "", "Lkotlin/collections/HashMap;", "r", "(Ljava/util/List;Z)Ljava/util/HashMap;", "Ljava/util/List;", "q", "()Ljava/util/List;", "setUriList", "(Ljava/util/List;)V", "Lorg/json/JSONObject;", "attachment", "g", "c", "t", "(Lorg/json/JSONObject;)V", "forwardExtra", "Landroid/util/SparseArray;", "h", "Landroid/util/SparseArray;", "getForwardExtraList", "()Landroid/util/SparseArray;", "setForwardExtraList", "(Landroid/util/SparseArray;)V", "forwardExtraList", "i", "chatLogTypeList", "j", "Ljava/util/HashMap;", "mapAttachment", "k", "mapForwardExtra", "l", "Z", "shareOriginal", "m", "Ljava/lang/String;", "textMessage", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0694y extends AbstractC0671k implements InterfaceC0670j {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<? extends Uri> uriList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public SparseArray<JSONObject> forwardExtraList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SparseArray<c> chatLogTypeList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final HashMap<c, HashMap<Uri, JSONObject>> mapAttachment;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final HashMap<c, HashMap<Uri, JSONObject>> mapForwardExtra;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean shareOriginal;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String textMessage;

    /* JADX INFO: renamed from: Fp.y$a */
    /* JADX INFO: compiled from: ConnectionOsStream.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Text.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.File.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694y(Intent intent) throws ConnectValidationException {
        String strOptString;
        super(intent);
        Intrinsics.j(intent, "intent");
        this.forwardExtraList = new SparseArray<>();
        this.chatLogTypeList = new SparseArray<>();
        this.mapAttachment = new HashMap<>();
        this.mapForwardExtra = new HashMap<>();
        if (!intent.hasExtra("android.intent.extra.STREAM")) {
            throw new ConnectValidationException(2132019378);
        }
        List<? extends Uri> listB = D2.c.b(intent, "android.intent.extra.STREAM", Uri.class);
        this.uriList = listB == null ? CollectionsKt.listOfNotNull(D2.c.c(intent, "android.intent.extra.STREAM", Uri.class)) : listB;
        this.shareOriginal = intent.getBooleanExtra("EXTRA_SHARE_ORIGINAL", false);
        String stringExtra = intent.getStringExtra("EXTRA_PACKAGE");
        if (stringExtra == null || StringsKt__StringsKt.z0(stringExtra)) {
            stringExtra = a2.a.a();
            intent.putExtra("EXTRA_PACKAGE", stringExtra);
        }
        if (intent.hasExtra("android.intent.extra.TEXT")) {
            this.textMessage = intent.getStringExtra("android.intent.extra.TEXT");
            String stringExtra2 = intent.getStringExtra("android.intent.extra.SUBJECT");
            if (stringExtra2 != null && !StringsKt__StringsKt.z0(stringExtra2)) {
                this.textMessage = stringExtra2 + " - " + this.textMessage;
            }
        }
        if (intent.hasExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY")) {
            long longExtra = intent.getLongExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY", 0L);
            boolean booleanExtra = intent.getBooleanExtra("EXTRA_FORCE_RE_UPLOAD", false);
            if (longExtra != 0 && !booleanExtra) {
                t(ShareManager.C0(longExtra));
            }
            this.forwardExtraList.put(0, getForwardExtra());
        }
        try {
            this.attachment = new JSONObject();
            JSONObject forwardExtra = getForwardExtra();
            if (forwardExtra != null && (strOptString = forwardExtra.optString("attachment", null)) != null) {
                if (AbstractC0671k.INSTANCE.a(intent)) {
                    this.attachment = new JSONObject(strOptString);
                } else {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    JSONObject jSONObject2 = this.attachment;
                    if (jSONObject2 != null) {
                        jSONObject2.put("w", jSONObject.optInt("w"));
                        jSONObject2.put("h", jSONObject.optInt("h"));
                        jSONObject2.put("name", jSONObject.optString("name"));
                    }
                }
            }
            JSONObject jSONObject3 = this.attachment;
            if (jSONObject3 != null) {
                jSONObject3.put("callingPkg", stringExtra);
            }
        } catch (JSONException unused) {
            Unit unit = Unit.a;
        }
    }

    public static /* synthetic */ HashMap s(C0694y c0694y, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return c0694y.r(list, z);
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) throws Exception {
        Uri uri;
        c cVarC = AbstractC0671k.b.INSTANCE.c(getType());
        n(this.chatLogTypeList, this.uriList);
        List<? extends Uri> list = this.uriList;
        if (list == null || list.isEmpty()) {
            uri = null;
        } else {
            List<? extends Uri> list2 = this.uriList;
            Intrinsics.g(list2);
            uri = list2.get(0);
        }
        Objects.toString(this.chatLogTypeList.get(0));
        c cVar = this.chatLogTypeList.get(0);
        Intrinsics.i(cVar, "get(...)");
        if (!d.i(cVar, uri)) {
            EnumC2843a enumC2843a = EnumC2843a.NormalDirect;
            if (userId == h.a.t()) {
                enumC2843a = EnumC2843a.Memo;
            }
            C2730t c2730tW0 = C2603J0.INSTANCE.j().W0(enumC2843a, new long[]{userId});
            ChatSendingLog.b bVarD = new ChatSendingLog.b(c2730tW0.getId(), cVarC, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).d(uri);
            c.a aVar = RL.c.Companion;
            ChatSendingLogRequest.f.u(c2730tW0, bVarD.i(aVar.f()).r(aVar.h()).c(p()).l(C0694y.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
            return;
        }
        List<? extends Uri> list3 = this.uriList;
        if (list3 == null || list3.isEmpty()) {
            throw new Exception("content empty");
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(getIntent().getLongExtra("EXTRA_FROM_CHATROOM_ID", 0L));
        boolean z = c2730tD0 != null && c2730tD0.q2();
        if (z) {
            EnumC1925a.O016.action(12).h();
        }
        InterfaceC0696a.UserId userId2 = new InterfaceC0696a.UserId(userId);
        List<? extends Uri> list4 = this.uriList;
        Intrinsics.g(list4);
        new C0659N(userId2, list4, this.textMessage, this.attachment, getForwardExtra(), this.chatLogTypeList, this.mapAttachment, this.mapForwardExtra, z, listener).h();
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) throws Exception {
        Uri uri;
        Op.c cVarC = AbstractC0671k.b.INSTANCE.c(getType());
        n(this.chatLogTypeList, this.uriList);
        List<? extends Uri> list = this.uriList;
        boolean z = false;
        if (list == null || list.isEmpty()) {
            uri = null;
        } else {
            List<? extends Uri> list2 = this.uriList;
            Intrinsics.g(list2);
            uri = list2.get(0);
        }
        Objects.toString(this.chatLogTypeList.get(0));
        Op.c cVar = this.chatLogTypeList.get(0);
        Intrinsics.i(cVar, "get(...)");
        if (!d.i(cVar, uri)) {
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
            if (c2730tD0 != null) {
                ChatSendingLog.b bVarD = new ChatSendingLog.b(c2730tD0.getId(), cVarC, 0, (Long) null, false, 28, (DefaultConstructorMarker) null).d(uri);
                c.a aVar = RL.c.Companion;
                ChatSendingLogRequest.f.u(c2730tD0, bVarD.i(aVar.f()).r(aVar.h()).c(p()).l(C0694y.class, "B").b(), ChatSendingLogRequest.c.Connect, listener, true);
                return;
            } else {
                if (listener != null) {
                    listener.onFailed(-1000, "chatRoom is not found");
                    return;
                }
                return;
            }
        }
        List<? extends Uri> list3 = this.uriList;
        if (list3 == null || list3.isEmpty()) {
            throw new Exception("content empty");
        }
        long longExtra = getIntent().getLongExtra("EXTRA_FROM_CHATROOM_ID", 0L);
        C2603J0.Companion companion = C2603J0.INSTANCE;
        C2730t c2730tD02 = companion.j().d0(longExtra);
        C2730t c2730tD03 = companion.j().d0(chatRoomId);
        boolean z2 = c2730tD02 != null && c2730tD02.q2();
        if (c2730tD03 != null && c2730tD03.q2()) {
            z = true;
        }
        boolean z3 = z2 ^ z;
        if (z3) {
            EnumC1925a.O016.action(12).h();
        }
        InterfaceC0696a.ChatRoomId chatRoomId2 = new InterfaceC0696a.ChatRoomId(chatRoomId);
        List<? extends Uri> list4 = this.uriList;
        Intrinsics.g(list4);
        new C0659N(chatRoomId2, list4, this.textMessage, this.attachment, getForwardExtra(), this.chatLogTypeList, this.mapAttachment, this.mapForwardExtra, z3, listener).h();
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(com.kakao.talk.activity.chatroom.c chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        boolean z = RL.c.Companion.h() == RL.c.HIGH;
        String str = u() ? this.textMessage : null;
        n(this.chatLogTypeList, this.uriList);
        HashMap mapS = s(this, this.uriList, false, 2, null);
        Set<Op.c> setKeySet = mapS.keySet();
        Intrinsics.i(setKeySet, "<get-keys>(...)");
        for (Op.c cVar : setKeySet) {
            List list = (List) mapS.get(cVar);
            Intrinsics.g(cVar);
            com.kakao.talk.activity.chatroom.c.ef(chatRoom, list, cVar, str, this.attachment, getForwardExtra(), ChatSendingLogRequest.c.Connect, this.shareOriginal, z, (Function1) null, 256, (Object) null);
        }
        Objects.toString(AbstractC0671k.b.INSTANCE.c(getType()));
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        C2603J0.Companion companion = C2603J0.INSTANCE;
        C2730t c2730tV0 = C2603J0.V0(companion.j(), 0L, EnumC2843a.Memo, null, 4, null);
        Objects.toString(AbstractC0671k.b.INSTANCE.c(getType()));
        n(this.chatLogTypeList, this.uriList);
        C2730t c2730tD0 = companion.j().d0(getIntent().getLongExtra("EXTRA_FROM_CHATROOM_ID", 0L));
        boolean z = c2730tD0 != null && c2730tD0.q2();
        HashMap<Op.c, List<Uri>> mapR = r(this.uriList, fromFileChatLog);
        Set<Op.c> setKeySet = mapR.keySet();
        Intrinsics.i(setKeySet, "<get-keys>(...)");
        for (Op.c cVar : setKeySet) {
            if (z) {
                try {
                    List<Uri> listEmptyList = mapR.get(cVar);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<Uri> list = listEmptyList;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (Uri uri : list) {
                            if (Intrinsics.e(uri.getScheme(), "file") && a1.a(new File(uri.getPath())) == null) {
                                Activity activityG = b.d.a().g();
                                activity = activityG != null ? activityG : null;
                                if (activity == null) {
                                    return;
                                }
                                n.a.T(activity);
                                return;
                            }
                        }
                    }
                    EnumC1925a.O016.action(12).h();
                } catch (Exception unused) {
                    continue;
                }
            }
            long id = c2730tV0.getId();
            Intrinsics.g(cVar);
            ChatSendingLog.b bVar = new ChatSendingLog.b(id, cVar, 0, (Long) null, false, 28, (DefaultConstructorMarker) null);
            RL.c cVarF = RL.c.Companion.f();
            RL.c cVar2 = RL.c.ORIGINAL;
            if (cVarF != cVar2) {
                cVar2 = RL.c.UNKNOWN;
            }
            if (cVar == Op.c.MultiPhoto) {
                List<Uri> list2 = mapR.get(cVar);
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        String string = ((Uri) it.next()).toString();
                        Intrinsics.i(string, "toString(...)");
                        bVar.a(new ChatSendingLog.SendingPhoto(string, cVar2.getValue(), false, (String) null, (String) null, 28, (DefaultConstructorMarker) null));
                    }
                }
            } else {
                List<Uri> list3 = mapR.get(cVar);
                if (list3 != null) {
                    Iterator<T> it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Activity activityD = bVar.d((Uri) it2.next());
                        if (activityD != null) {
                            activity = activityD;
                            break;
                        }
                    }
                    if (activity == null) {
                        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                    }
                }
                if (cVar == Op.c.Photo) {
                    bVar.i(RL.c.Companion.f());
                } else if (cVar == Op.c.Video) {
                    bVar.r(RL.c.Companion.h());
                }
            }
            if (u()) {
                bVar.j(this.textMessage);
            }
            if (getForwardExtra() != null && !z) {
                bVar.f(getForwardExtra());
            }
            ChatSendingLogRequest.f.u(c2730tV0, bVar.b(), ChatSendingLogRequest.c.Connect, listener, false);
        }
    }

    public final JSONObject p() {
        JSONObject jSONObject = this.attachment;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final List<Uri> q() {
        return this.uriList;
    }

    public final HashMap<Op.c, List<Uri>> r(List<? extends Uri> uriList, boolean fromFileChatLog) {
        HashMap<Op.c, List<Uri>> map = new HashMap<>();
        if (uriList != null) {
            List<? extends Uri> list = uriList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Uri uri = (Uri) obj;
                Op.c cVar = this.chatLogTypeList.get(i);
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new ArrayList());
                }
                Boolean boolValueOf = null;
                if (cVar != Op.c.File) {
                    List<Uri> list2 = map.get(cVar);
                    if (list2 != null) {
                        boolValueOf = Boolean.valueOf(list2.add(uri));
                    }
                } else if (l.e(l.b.f(App.I.a(), uri), false, fromFileChatLog)) {
                    List<Uri> list3 = map.get(cVar);
                    if (list3 != null) {
                        boolValueOf = Boolean.valueOf(list3.add(uri));
                    }
                } else {
                    boolValueOf = Unit.a;
                }
                arrayList.add(boolValueOf);
                i = i2;
            }
        }
        Op.c cVar2 = Op.c.Photo;
        if (map.containsKey(cVar2)) {
            List<Uri> list4 = map.get(cVar2);
            if ((list4 != null ? list4.size() : 0) > 1 && f.a.w2()) {
                Op.c cVar3 = Op.c.MultiPhoto;
                List<Uri> list5 = map.get(cVar2);
                Intrinsics.g(list5);
                map.put(cVar3, list5);
                map.remove(cVar2);
            }
        }
        return map;
    }

    public void t(JSONObject jSONObject) {
        this.forwardExtra = jSONObject;
    }

    public final boolean u() {
        int i = a.a[AbstractC0671k.b.INSTANCE.c(getType()).ordinal()];
        return i == 1 || i == 2;
    }
}
