package M80;

import androidx.lifecycle.i0;
import androidx.lifecycle.l0;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SameCiDaggerViewModelFactoryModule.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0002¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0002¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LM80/d;", "Landroidx/lifecycle/l0$c;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/i0;", "Lmx0/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "creators", "<init>", "(Ljava/util/Map;)V", "T", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/i0;", "b", "Ljava/util/Map;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d implements l0.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<Class<? extends i0>, mx0.a<i0>> creators;

    public d(Map<Class<? extends i0>, mx0.a<i0>> map) {
        Intrinsics.j(map, "creators");
        this.creators = map;
    }

    public <T extends i0> T create(Class<T> modelClass) {
        Object next;
        mx0.a aVar;
        Intrinsics.j(modelClass, "modelClass");
        Iterator<T> it = this.creators.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (modelClass.isAssignableFrom((Class) ((Map.Entry) next).getKey())) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (aVar = (mx0.a) entry.getValue()) == null) {
            throw new IllegalArgumentException("unknown model class " + modelClass);
        }
        try {
            Object obj = aVar.get();
            Intrinsics.h(obj, "null cannot be cast to non-null type T of com.kakaopay.account.sameci.di.SameCiDaggerViewModelFactory.create");
            return (T) obj;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
