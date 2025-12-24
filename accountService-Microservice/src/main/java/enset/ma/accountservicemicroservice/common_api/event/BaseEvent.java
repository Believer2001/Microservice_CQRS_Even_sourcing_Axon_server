package enset.ma.accountservicemicroservice.common_api.event;


public abstract  class BaseEvent<T> {
    private  T id;
    public BaseEvent(T id) {
        this.id = id;
    }

    public T getId() {
        return id;
    }
}
