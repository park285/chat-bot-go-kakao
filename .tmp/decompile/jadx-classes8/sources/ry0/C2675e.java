package ry0;

import Ho.a;
import Ry0.b;
import Ry0.w;
import com.kakao.talk.chatroom.ChatLastMessageAttachment;
import com.kakao.talk.db.model.PostObject;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.modules.d;
import kotlinx.serialization.modules.e;

/* JADX INFO: renamed from: hp.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLastMessageAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lhp/e;", "", "<init>", "()V", "", "json", "Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "c", "(Ljava/lang/String;)Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "lastMessageAttachment", "d", "(Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;)Ljava/lang/String;", "Lkotlinx/serialization/modules/d;", "b", "Lkotlinx/serialization/modules/d;", "postSerializersModule", "LRy0/b;", "LRy0/b;", "getJson", "()LRy0/b;", "Json", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2675e {
    public static final C2675e a = new C2675e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final d postSerializersModule;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final b Json;
    public static final int d;

    static {
        e eVar = new e();
        kotlinx.serialization.modules.b bVar = new kotlinx.serialization.modules.b(Reflection.c(PostObject.class), (KSerializer) null);
        bVar.c(Reflection.c(PostObject.Text.class), PostObject.Text.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Button.class), PostObject.Button.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Header.class), PostObject.Header.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Sticon.class), PostObject.Sticon.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Image.class), PostObject.Image.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Video.class), PostObject.Video.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.File.class), PostObject.File.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Schedule.class), PostObject.Schedule.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Poll.class), PostObject.Poll.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Scrap.class), PostObject.Scrap.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Polls.class), PostObject.Polls.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Quiz.class), PostObject.Quiz.INSTANCE.serializer());
        bVar.c(Reflection.c(PostObject.Unknown.class), PostObject.Unknown.INSTANCE.serializer());
        bVar.a(eVar);
        eVar.f(Reflection.c(Date.class), C2621S0.a);
        eVar.f(Reflection.c(Boolean.TYPE), a.a);
        postSerializersModule = eVar.h();
        Json = w.b((b) null, new Function1() { // from class: hp.d
            public final Object invoke(Object obj) {
                return C2675e.b((Ry0.e) obj);
            }
        }, 1, (Object) null);
        d = 8;
    }

    public static final Unit b(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.n(postSerializersModule);
        return Unit.a;
    }

    public final ChatLastMessageAttachment c(String json) {
        Intrinsics.j(json, "json");
        b bVar = Json;
        bVar.a();
        return (ChatLastMessageAttachment) bVar.c(ChatLastMessageAttachment.INSTANCE.serializer(), json);
    }

    public final String d(ChatLastMessageAttachment lastMessageAttachment) {
        Intrinsics.j(lastMessageAttachment, "lastMessageAttachment");
        b bVar = Json;
        bVar.a();
        return bVar.b(ChatLastMessageAttachment.INSTANCE.serializer(), lastMessageAttachment);
    }
}
