package Cy0;

import androidx.lifecycle.X;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a?\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0000*\u00020\u0006*\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"T", "Landroidx/lifecycle/X;", "", "key", "defaultValue", "Lkotlin/properties/ReadWriteProperty;", "", "b", "(Landroidx/lifecycle/X;Ljava/lang/String;Ljava/lang/Object;)Lkotlin/properties/ReadWriteProperty;", "d", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J&\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"c90/t$a", "Lkotlin/properties/ReadWriteProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements ReadWriteProperty<Object, T> {
        public final /* synthetic */ String a;
        public final /* synthetic */ X b;
        public final /* synthetic */ T c;

        public a(String str, X x, T t) {
            this.a = str;
            this.b = x;
            this.c = t;
        }

        public T getValue(Object thisRef, KProperty<?> property) {
            Intrinsics.j(thisRef, "thisRef");
            Intrinsics.j(property, "property");
            String name = this.a;
            if (name == null) {
                name = property.getName();
            }
            if (!this.b.e(name)) {
                this.b.n(name, this.c);
            }
            return (T) this.b.f(name);
        }

        public void setValue(Object thisRef, KProperty<?> property, T value) {
            Intrinsics.j(thisRef, "thisRef");
            Intrinsics.j(property, "property");
            String name = this.a;
            if (name == null) {
                name = property.getName();
            }
            this.b.n(name, value);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"c90/t$b", "Lkotlin/properties/ReadWriteProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements ReadWriteProperty<Object, T> {
        public final /* synthetic */ String a;
        public final /* synthetic */ X b;
        public final /* synthetic */ T c;

        public b(String str, X x, T t) {
            this.a = str;
            this.b = x;
            this.c = t;
        }

        public T getValue(Object thisRef, KProperty<?> property) {
            Intrinsics.j(thisRef, "thisRef");
            Intrinsics.j(property, "property");
            String name = this.a;
            if (name == null) {
                name = property.getName();
            }
            T t = (T) this.b.f(name);
            if (t != null) {
                return t;
            }
            T t2 = this.c;
            if (t2 != null) {
                this.b.n(name, t2);
                return this.c;
            }
            throw new IllegalStateException("Property '" + property.getName() + "' (key: " + name + ") is not initialized in SavedStateHandle yet.");
        }

        public void setValue(Object thisRef, KProperty<?> property, T value) {
            Intrinsics.j(thisRef, "thisRef");
            Intrinsics.j(property, "property");
            Intrinsics.j(value, "value");
            String name = this.a;
            if (name == null) {
                name = property.getName();
            }
            this.b.n(name, value);
        }
    }

    public static final <T> ReadWriteProperty<Object, T> b(X x, String str, T t) {
        return new a(str, x, t);
    }

    public static /* synthetic */ ReadWriteProperty c(X x, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return b(x, str, obj);
    }

    public static final <T> ReadWriteProperty<Object, T> d(X x, String str, T t) {
        return new b(str, x, t);
    }

    public static /* synthetic */ ReadWriteProperty e(X x, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return d(x, str, obj);
    }
}
