package order_trans;

public interface trans_class_interface {
    void showTrans(int order_id, String order_datetime, String order_items, int order_total, int cs_id);
    void updateTrans(int order_id, String order_items, int order_total);
    void deleteTrans(int order_id);
}
