package rq;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.core.loco.model.proto.LocoGetConfStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ry0.M;

/* JADX INFO: compiled from: LocoGetConfDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroid/content/Context;", "Lc3/h;", "Lcom/kakao/talk/core/loco/model/proto/LocoGetConfStore;", "b", "Lkotlin/properties/ReadOnlyProperty;", "c", "(Landroid/content/Context;)Lc3/h;", "locoGetConfStore", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f {
    public static final /* synthetic */ KProperty<Object>[] a = {Reflection.l(new PropertyReference1Impl(f.class, "locoGetConfStore", "getLocoGetConfStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1))};
    public static final ReadOnlyProperty b = b3.a.b("loco_get_conf_store.pb", tq.b.a, new d3.b(new Function1() { // from class: rq.d
        public final Object invoke(Object obj) {
            return f.d((CorruptionException) obj);
        }
    }), new Function1() { // from class: rq.e
        public final Object invoke(Object obj) {
            return f.e((Context) obj);
        }
    }, (M) null, 16, (Object) null);

    public static final c3.h<LocoGetConfStore> c(Context context) {
        Intrinsics.j(context, "<this>");
        return (c3.h) b.getValue(context, a[0]);
    }

    public static final LocoGetConfStore d(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        LocoGetConfStore defaultInstance = LocoGetConfStore.getDefaultInstance();
        Intrinsics.i(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public static final List e(Context context) {
        Intrinsics.j(context, "it");
        return kotlin.collections.i.listOf(new j(context));
    }
}
