class HeroPagerAdapter(private val items: List<Hero>)
    : RecyclerView.Adapter<HeroPagerAdapter.VH>(){
    inner class VH(v: View): RecyclerView.ViewHolder(v) {
        private val img = v.findViewById<ImageView>(R.id.imgHero)
        private val t = v.findViewById<TextView>(R.id.tvHeroTitle)
        private val d = v.findViewById<TextView>(R.id.tvHeroDesc)
        fun bind(h: Hero){ t.text=h.title; d.text=h.desc; img.setImageResource(h.imageRes) }
    }
    override fun onCreateViewHolder(p: ViewGroup, vt: Int)=
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_hero,p,false))
    override fun getItemCount()=items.size
    override fun onBindViewHolder(h: VH, i:Int)=h.bind(items[i])

}