package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class SerializedCollection implements Externalizable {
    private static final long serialVersionUID = 0;
    private Collection<?> collection;
    private final int tag;

    public SerializedCollection(AbstractCollection abstractCollection, int i3) {
        this.collection = abstractCollection;
        this.tag = i3;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Collection<?> collectionH;
        d.e(objectInput, "input");
        byte b3 = objectInput.readByte();
        int i3 = b3 & 1;
        if ((b3 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b3) + '.');
        }
        int i6 = objectInput.readInt();
        if (i6 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i6 + '.');
        }
        int i7 = 0;
        if (i3 == 0) {
            ListBuilder listBuilder = new ListBuilder(i6);
            while (i7 < i6) {
                listBuilder.add(objectInput.readObject());
                i7++;
            }
            collectionH = listBuilder.h();
        } else {
            if (i3 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i3 + '.');
            }
            SetBuilder setBuilder = new SetBuilder(new MapBuilder(i6));
            while (i7 < i6) {
                setBuilder.add(objectInput.readObject());
                i7++;
            }
            collectionH = setBuilder.b();
        }
        this.collection = collectionH;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        d.e(objectOutput, "output");
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }
}
