package Ry0;

import Ny0.a;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.content.BasicContent;
import com.kakao.talk.bubble.alimtalk.model.content.UnknownContent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;

/* JADX INFO: renamed from: Nm.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkAttachmentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR*\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LNm/b;", "", "<init>", "()V", "", "typeString", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "a", "(Ljava/lang/String;)Lkotlinx/serialization/KSerializer;", "", "b", "Ljava/util/Map;", "serializerMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0807b {
    public static final C0807b a = new C0807b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, KSerializer<? extends AlimtalkContent>> serializerMap = w.n(new Pair[]{TuplesKt.a("basic", a.u(BasicContent.INSTANCE.serializer())), TuplesKt.a("update", a.u(UnknownContent.INSTANCE.serializer()))});
    public static final int c = 8;

    public final KSerializer<? extends AlimtalkContent> a(String typeString) {
        KSerializer<? extends AlimtalkContent> kSerializer;
        return (typeString == null || (kSerializer = serializerMap.get(typeString)) == null) ? UnknownContent.INSTANCE.serializer() : kSerializer;
    }
}
