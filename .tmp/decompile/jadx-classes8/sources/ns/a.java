package ns;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OpenLinkBaseDaoImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001\u001cBk\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\b\b\u0012)\u0010\f\u001a%\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0002\b\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!R%\u0010\t\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R7\u0010\f\u001a%\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%¨\u0006&"}, d2 = {"Lns/a;", "T", "E", "OptionFromParameter", "Los/a;", "Lqs/a;", "roomDao", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "toEntity", "Lkotlin/Function2;", "Lns/a$a;", "fromEntity", "fromEntityOption", "<init>", "(Lqs/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lns/a$a;)V", "", "primaryKey", "get", "(J)Ljava/lang/Object;", "t", "", "e", "(Ljava/lang/Object;)V", "d", "", "getAll", "()Ljava/util/List;", "a", "()V", "", "b", "(J)I", "Lqs/a;", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", "Lns/a$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a<T, E, OptionFromParameter> implements os.a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final qs.a<E> roomDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<T, E> toEntity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function2<E, Options<OptionFromParameter>, T> fromEntity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Options<OptionFromParameter> fromEntityOption;

    /* JADX INFO: renamed from: ns.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: OpenLinkBaseDaoImpl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000*\u0004\b\u0003\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lns/a$a;", "T", "", "value", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final T value;

        /* JADX WARN: Illegal instructions before constructor call */
        public Options() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            this(defaultConstructorMarker, 1, defaultConstructorMarker);
        }

        public final T a() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Options) && Intrinsics.e(this.value, ((Options) other).value);
        }

        public int hashCode() {
            T t = this.value;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return "Options(value=" + this.value + ")";
        }

        public Options(T t) {
            this.value = t;
        }

        public /* synthetic */ Options(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(qs.a<E> aVar, Function1<? super T, ? extends E> function1, Function2<? super E, ? super Options<OptionFromParameter>, ? extends T> function2, Options<OptionFromParameter> options) {
        Intrinsics.j(aVar, "roomDao");
        Intrinsics.j(function1, "toEntity");
        Intrinsics.j(function2, "fromEntity");
        this.roomDao = aVar;
        this.toEntity = function1;
        this.fromEntity = function2;
        this.fromEntityOption = options;
    }

    @Override // os.a
    public void a() {
        this.roomDao.a();
    }

    @Override // os.a
    public int b(long primaryKey) {
        return this.roomDao.b(primaryKey);
    }

    @Override // os.a
    public void d(T t) {
        if (t == null) {
            return;
        }
        this.roomDao.d((E) this.toEntity.invoke(t));
    }

    @Override // os.a
    public void e(T t) {
        if (t == null) {
            return;
        }
        Object objInvoke = this.toEntity.invoke(t);
        if (this.roomDao.d((E) objInvoke) == 0) {
            try {
                this.roomDao.e((E) objInvoke);
            } catch (Exception unused) {
            }
        }
    }

    @Override // os.a
    public T get(long primaryKey) {
        return (T) this.fromEntity.invoke(this.roomDao.get(primaryKey), this.fromEntityOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // os.a
    public List<T> getAll() {
        List<E> all = this.roomDao.getAll();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            Object objInvoke = this.fromEntity.invoke(it.next(), this.fromEntityOption);
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    public /* synthetic */ a(qs.a aVar, Function1 function1, Function2 function2, Options options, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, function1, function2, (i & 8) != 0 ? null : options);
    }
}
