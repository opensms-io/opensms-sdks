# frozen_string_literal: true

require_relative "base"

module Opensms
  module Resources
    # The +lookups+ resource: number lookups (country, carrier, porting).
    # Accessed as +client.lookups+.
    class Lookups < Base
      # Read the effective workspace price and saved evidence status.
      #
      # @param params [Hash] :to (E.164, required)
      # @return [Hash{Symbol => String, Boolean, nil}] LookupQuote with string
      #   :to, :country, :price and :currency, Boolean :cached, :fresh and
      #   :available, and string or nil :checked_at.
      def quote(params = nil, **kwargs)
        query = Models.build(merge(params, kwargs), %i[to], required: %i[to])
        http_get("/v1/lookup/quote", query)
      end

      # POST /v1/lookup -> 200 (completed) or 202 (pending) Lookup.
      #
      # @param params [Hash] :to (E.164, required)
      # @return [Hash] Lookup
      def create(params = nil, idempotency_key: nil, **kwargs)
        body = Models.build(merge(params, kwargs), %i[to], required: %i[to])
        @transport.request(:post, "/v1/lookup", body: body, idempotency_key: idem(idempotency_key))
      end

      # GET /v1/lookup/{id} -> Lookup.
      def get(id)
        http_get(path("/v1/lookup", id!(id)))
      end
    end
  end
end
