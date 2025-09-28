class DestHorizontalAdapter(private val items: List<Destination>)
    : RecyclerView.Adapter<DestHorizontalAdapter.VH>(){
    inner class VH(v: View): RecyclerView.ViewHolder(v){
        private val img=v.findViewById<ImageView>(R.id.imgThumb)
        private val title=v.findViewById<TextView>(R.id.tvTitle)
        private val rating=v.findViewById<TextView>(R.id.tvRating)
        fun bind(d:Destination){ title.text=d.title; rating.text=d.rating.toString(); img.setImageResource(d.imageRes) }
    }
    override fun onCreateViewHolder(p:ViewGroup,vt:Int)=
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_card_small,p,false))
    override fun getItemCount()=items.size
    override fun onBindViewHolder(h:VH,i:Int)=h.bind(items[i])
}