package Ry0;

import com.kakao.talk.bubble.leverage.model.content.CarouselChildContent;
import com.kakao.talk.bubble.leverage.model.content.CommerceContent;
import com.kakao.talk.bubble.leverage.model.content.FeedContent;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import com.kakao.talk.bubble.leverage.model.content.UnknownContent;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;

/* JADX INFO: renamed from: Vm.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CarouselContentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LVm/f;", "", "<init>", "()V", "", "typeString", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "a", "(Ljava/lang/String;)Lkotlinx/serialization/KSerializer;", "", "b", "Ljava/util/Map;", "validChildSerializerMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1107f {
    public static final C1107f a = new C1107f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, KSerializer<? extends CarouselChildContent>> validChildSerializerMap = w.n(new Pair[]{TuplesKt.a("commerce", CommerceContent.INSTANCE.serializer()), TuplesKt.a("feed", FeedContent.INSTANCE.serializer()), TuplesKt.a("list", ListContent.INSTANCE.serializer()), TuplesKt.a("noti", NotiContent.INSTANCE.serializer())});
    public static final int c = 8;

    public final KSerializer<? extends CarouselChildContent> a(String typeString) {
        KSerializer<? extends CarouselChildContent> kSerializer;
        if (typeString != null) {
            String lowerCase = typeString.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && (kSerializer = validChildSerializerMap.get(lowerCase)) != null) {
                return kSerializer;
            }
        }
        return UnknownContent.INSTANCE.serializer();
    }
}
