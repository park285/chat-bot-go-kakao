package ry0;

import fs.InterfaceC2521a;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import os.a;

/* JADX INFO: renamed from: ms.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CachedOpenLinkBaseDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lms/a;", "Lfs/a;", "T", "Los/a;", "dao", "<init>", "(Los/a;)V", "", "primaryKey", "f", "(J)Lfs/a;", "t", "", "h", "(Lfs/a;)V", "g", "", "b", "(J)I", "c", "", "getAll", "()Ljava/util/List;", "a", "()V", "Los/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isAllLoaded", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2987a<T extends InterfaceC2521a> implements a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a<T> dao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, T> cache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ReentrantReadWriteLock lock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AtomicBoolean isAllLoaded;

    public C2987a(a<T> aVar) {
        Intrinsics.j(aVar, "dao");
        this.dao = aVar;
        this.cache = new ConcurrentHashMap<>();
        this.lock = new ReentrantReadWriteLock();
        this.isAllLoaded = new AtomicBoolean(false);
    }

    @Override // os.a
    public void a() {
        try {
            this.lock.writeLock().lock();
            this.dao.a();
            this.cache.clear();
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    @Override // os.a
    public int b(long primaryKey) {
        try {
            this.lock.writeLock().lock();
            int iB = this.dao.b(primaryKey);
            this.cache.remove(Long.valueOf(primaryKey));
            return iB;
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    @Override // os.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T get(long primaryKey) {
        try {
            this.lock.readLock().lock();
            T t = this.cache.get(Long.valueOf(primaryKey));
            if (t != null) {
                return t;
            }
            try {
                this.lock.writeLock().lock();
                T t2 = this.dao.get(primaryKey);
                if (t2 != null) {
                    this.cache.put(Long.valueOf(primaryKey), t2);
                } else {
                    t2 = null;
                }
                return t2;
            } finally {
                this.lock.writeLock().unlock();
            }
        } finally {
            this.lock.readLock().unlock();
        }
    }

    public final T f(long primaryKey) {
        return this.cache.get(Long.valueOf(primaryKey));
    }

    @Override // os.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(T t) {
        if (t == null) {
            return;
        }
        try {
            this.lock.writeLock().lock();
            this.dao.d(t);
            this.cache.put(Long.valueOf(t.a()), t);
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    @Override // os.a
    public List<T> getAll() {
        List<T> list;
        if (this.isAllLoaded.get()) {
            try {
                this.lock.readLock().lock();
                Collection<T> collectionValues = this.cache.values();
                Intrinsics.i(collectionValues, "<get-values>(...)");
                if (!collectionValues.isEmpty()) {
                    Collection<T> collectionValues2 = this.cache.values();
                    Intrinsics.i(collectionValues2, "<get-values>(...)");
                    return CollectionsKt.toList(collectionValues2);
                }
            } finally {
                this.lock.readLock().unlock();
            }
        }
        try {
            this.lock.writeLock().lock();
            List<T> all = this.dao.getAll();
            if (all != null) {
                List<T> list2 = all;
                for (T t : list2) {
                    this.cache.put(Long.valueOf(t.a()), (T) t);
                }
                list = list2;
            } else {
                list = null;
            }
            this.isAllLoaded.set(true);
            this.lock.writeLock().unlock();
            return list;
        } catch (Throwable th) {
            this.lock.writeLock().unlock();
            throw th;
        }
    }

    @Override // os.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(T t) {
        if (t == null) {
            return;
        }
        try {
            this.lock.writeLock().lock();
            this.dao.e(t);
            this.cache.put(Long.valueOf(t.a()), t);
        } finally {
            this.lock.writeLock().unlock();
        }
    }
}
