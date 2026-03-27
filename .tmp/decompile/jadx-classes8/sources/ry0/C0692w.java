package ry0;

import L00.a2;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.manager.send.ChatSendingLogRequest;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import com.kakao.talk.model.media.FileItem;
import com.kakao.talk.util.l;
import eA.C1938i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;
import org.json.JSONObject;
import rx0.a;
import ry0.A0;
import ry0.AbstractC0671k;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.C3230H;
import ry0.InterfaceC0696a;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;

/* JADX INFO: renamed from: Fp.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsFile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J#\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a*\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\"\u0010&\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010*\u001a\u0004\u0018\u00010 8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.Rh\u00104\u001aV\u0012\u0004\u0012\u00020,\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 00j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 `100j*\u0012\u0004\u0012\u00020,\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 00j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 `1`18\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103Rh\u00106\u001aV\u0012\u0004\u0012\u00020,\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 00j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 `100j*\u0012\u0004\u0012\u00020,\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 00j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020 `1`18\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103¨\u00068"}, d2 = {"LFp/w;", "LFp/k;", "LFp/j;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Lcom/kakao/talk/activity/chatroom/c;", "chatRoomFragment", "", "e", "(Lcom/kakao/talk/activity/chatroom/c;)V", "Lcom/kakao/talk/manager/send/m;", "listener", "", "reason", "", "fromFileChatLog", "f", "(Lcom/kakao/talk/manager/send/m;Ljava/lang/String;Z)V", "", "userId", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "", "Landroid/net/Uri;", "p", "(Ljava/util/List;)Ljava/util/List;", "Ljava/util/List;", "uriList", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "q", "()Lorg/json/JSONObject;", "setAttachment", "(Lorg/json/JSONObject;)V", "attachment", "g", "c", "setForwardExtra", "forwardExtra", "Landroid/util/SparseArray;", "LOp/c;", "h", "Landroid/util/SparseArray;", "chatLogTypeList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "i", "Ljava/util/HashMap;", "mapAttachment", "j", "mapForwardExtra", "k", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0692w extends AbstractC0671k implements InterfaceC0670j {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<? extends Uri> uriList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public JSONObject attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public JSONObject forwardExtra;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SparseArray<Op.c> chatLogTypeList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Op.c, HashMap<Uri, JSONObject>> mapAttachment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final HashMap<Op.c, HashMap<Uri, JSONObject>> mapForwardExtra;

    /* JADX INFO: renamed from: Fp.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConnectionOsFile.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFp/w$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return (D2.c.b(intent, "android.intent.extra.STREAM", Uri.class) == null && D2.c.c(intent, "android.intent.extra.STREAM", Uri.class) == null) ? false : true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Fp.w$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConnectionOsFile.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.ConnectionOsFile$connect$1$2", f = "ConnectionOsFile.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Uri D;
        public final /* synthetic */ com.kakao.talk.activity.chatroom.c E;
        public final /* synthetic */ C0692w F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Uri uri, com.kakao.talk.activity.chatroom.c cVar, C0692w c0692w, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = uri;
            this.E = cVar;
            this.F = c0692w;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Tp.a.a.b(new C1938i(14, new Object[]{Boxing.e(this.E.N3().getId()), i.listOf(FileItem.CREATOR.e(l.s(this.D))), this.F.getAttachment()}));
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Fp.w$c */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Fp/w$c", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ com.kakao.talk.activity.chatroom.c C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CoroutineExceptionHandler.a aVar, com.kakao.talk.activity.chatroom.c cVar) {
            super(aVar);
            this.C = cVar;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            Tp.a.a.b(new C1938i(14, new Object[]{Long.valueOf(this.C.N3().getId()), null, null}));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0692w(Intent intent) throws ConnectValidationException {
        Uri uri;
        super(intent);
        Intrinsics.j(intent, "intent");
        this.attachment = new JSONObject();
        this.chatLogTypeList = new SparseArray<>();
        this.mapAttachment = new HashMap<>();
        this.mapForwardExtra = new HashMap<>();
        try {
            String stringExtra = intent.getStringExtra("EXTRA_CHAT_ATTACHMENT");
            if (stringExtra != null && !StringsKt__StringsKt.z0(stringExtra)) {
                this.attachment = new JSONObject(stringExtra);
            }
            try {
                String stringExtra2 = intent.getStringExtra("EXTRA_PACKAGE");
                if (stringExtra2 == null || StringsKt__StringsKt.z0(stringExtra2)) {
                    stringExtra2 = a2.a.a();
                    intent.putExtra("EXTRA_PACKAGE", stringExtra2);
                }
                if (stringExtra2 != null && !StringsKt__StringsKt.z0(stringExtra2) && !this.attachment.has("callingPkg")) {
                    this.attachment.put("callingPkg", stringExtra2);
                }
            } catch (JSONException unused) {
            }
            List<? extends Uri> listB = D2.c.b(intent, "android.intent.extra.STREAM", Uri.class);
            if (listB == null && ((uri = (Uri) D2.c.c(intent, "android.intent.extra.STREAM", Uri.class)) == null || (listB = i.listOf(uri)) == null)) {
                throw new Exception();
            }
            this.uriList = listB;
        } catch (Exception unused2) {
            throw new ConnectValidationException(2132019378);
        }
    }

    @Override // ry0.InterfaceC0663c
    public void a(m listener, long userId) {
        List<Uri> listP;
        n(this.chatLogTypeList, this.uriList);
        List<? extends Uri> list = this.uriList;
        if (list == null || (listP = p(list)) == null) {
            return;
        }
        new C0659N(new InterfaceC0696a.UserId(userId), listP, null, this.attachment, getForwardExtra(), this.chatLogTypeList, this.mapAttachment, this.mapForwardExtra, false, listener).h();
    }

    @Override // ry0.InterfaceC0663c
    public void b(m listener, long chatRoomId) {
        List<Uri> listP;
        n(this.chatLogTypeList, this.uriList);
        List<? extends Uri> list = this.uriList;
        if (list == null || (listP = p(list)) == null) {
            return;
        }
        new C0659N(new InterfaceC0696a.ChatRoomId(chatRoomId), listP, null, this.attachment, getForwardExtra(), this.chatLogTypeList, this.mapAttachment, this.mapForwardExtra, false, listener).h();
    }

    @Override // ry0.InterfaceC0663c
    /* JADX INFO: renamed from: c, reason: from getter */
    public JSONObject getForwardExtra() {
        return this.forwardExtra;
    }

    @Override // ry0.InterfaceC0670j
    public void e(com.kakao.talk.activity.chatroom.c chatRoomFragment) {
        List<Uri> listP;
        Intrinsics.j(chatRoomFragment, "chatRoomFragment");
        Objects.toString(AbstractC0671k.b.INSTANCE.c(getType()));
        List<? extends Uri> list = this.uriList;
        if (list == null || (listP = p(list)) == null) {
            C3093Z.g(2132025600, 0, null, 0L, 14, null);
            Tp.a.a.b(new C1938i(14, new Object[]{Long.valueOf(chatRoomFragment.N3().getId()), null, null}));
            return;
        }
        for (Uri uri : listP) {
            if (Intrinsics.e("file", uri.getScheme())) {
                Tp.a.a.b(new C1938i(14, new Object[]{Long.valueOf(chatRoomFragment.N3().getId()), i.listOf(FileItem.CREATOR.c(uri)), this.attachment}));
            } else {
                C3230H.E(chatRoomFragment.requireContext(), false, null, null, null, 30, null);
                C3093Z.g(2132025599, 0, null, 0L, 14, null);
                i.d(N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null))), new c(CoroutineExceptionHandler.M0, chatRoomFragment), (O) null, new M(uri, chatRoomFragment, this, null), 2, (Object) null);
            }
        }
    }

    @Override // ry0.InterfaceC0670j
    public void f(m listener, String reason, boolean fromFileChatLog) {
        List<Uri> listP;
        C2730t c2730tV0 = C2603J0.V0(C2603J0.INSTANCE.j(), 0L, EnumC2843a.Memo, null, 4, null);
        List<? extends Uri> list = this.uriList;
        if (list == null || (listP = p(list)) == null) {
            return;
        }
        Iterator<T> it = listP.iterator();
        while (it.hasNext()) {
            ChatSendingLogRequest.f.u(c2730tV0, new ChatSendingLog.b(c2730tV0.getId(), AbstractC0671k.b.INSTANCE.c(getType()), 0, (Long) null, false, 28, (DefaultConstructorMarker) null).c(this.attachment).d((Uri) it.next()).l(C0692w.class, "C").b(), ChatSendingLogRequest.c.Connect, listener, false);
        }
    }

    public final List<Uri> p(List<? extends Uri> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (l.d(l.b.f(App.I.a(), (Uri) obj), true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final JSONObject getAttachment() {
        return this.attachment;
    }
}
