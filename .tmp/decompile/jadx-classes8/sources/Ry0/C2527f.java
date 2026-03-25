package Ry0;

import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusNotiContent;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;

/* JADX INFO: renamed from: gn.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusCarouselContentSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lgn/f;", "", "<init>", "()V", "", "typeString", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "a", "(Ljava/lang/String;)Lkotlinx/serialization/KSerializer;", "", "b", "Ljava/util/Map;", "validChildSerializerMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2527f {
    public static final C2527f a = new C2527f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<String, KSerializer<? extends PlusCarouselChildContent>> validChildSerializerMap = w.n(new Pair[]{TuplesKt.a("commerce", PlusCommerceContent.INSTANCE.serializer()), TuplesKt.a("feed", PlusFeedContent.INSTANCE.serializer()), TuplesKt.a("list", PlusListContent.INSTANCE.serializer()), TuplesKt.a("noti", PlusNotiContent.INSTANCE.serializer())});
    public static final int c = 8;

    public final KSerializer<? extends PlusCarouselChildContent> a(String typeString) {
        if (typeString == null) {
            return null;
        }
        String lowerCase = typeString.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            return validChildSerializerMap.get(lowerCase);
        }
        return null;
    }
}
